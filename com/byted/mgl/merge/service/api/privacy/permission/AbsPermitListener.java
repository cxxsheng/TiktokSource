package com.byted.mgl.merge.service.api.privacy.permission;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes30.dex */
public abstract class AbsPermitListener {
    public boolean mAnyPermissionDenied;
    public Looper mLooper;
    public final Set<String> mPermissions;
    public final List<PermitResult> mResultList;

    public abstract void onDenied(List<PermitResult> list);

    public abstract void onGranted();

    public synchronized boolean shouldInvokeImmediatelyWhenDenied() {
        return true;
    }

    public AbsPermitListener() {
        this.mPermissions = new HashSet(1);
        this.mResultList = new ArrayList();
        this.mAnyPermissionDenied = false;
        this.mLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    }

    public final synchronized void registerPermissions(Set<String> set) {
        this.mPermissions.addAll(set);
    }

    public AbsPermitListener(Looper looper) {
        this.mPermissions = new HashSet(1);
        this.mResultList = new ArrayList();
        this.mAnyPermissionDenied = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        this.mLooper = looper;
    }

    public synchronized boolean shouldIgnorePermissionNotFound(String str) {
        BdpLogService bdpLogService = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Permission not found: ");
        sb.append(str);
        bdpLogService.d("PermissionsResultListener", StringBuilderCache.release(sb));
        return true;
    }

    private boolean isDenied(String str, PermitResult.Type type) {
        if (type != PermitResult.Type.DENIED) {
            if (!shouldIgnorePermissionNotFound(str) && type == PermitResult.Type.NOT_FOUND) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final synchronized boolean onResult(String str, int i, boolean z) {
        if (i == 0) {
            return onResult(str, PermitResult.Type.GRANTED, z);
        }
        return onResult(str, PermitResult.Type.DENIED, z);
    }

    public final synchronized boolean onResult(String str, PermitResult.Type type, boolean z) {
        if (!this.mPermissions.remove(str)) {
            return false;
        }
        PermitResult permitResult = new PermitResult(str, type, z);
        this.mResultList.add(permitResult);
        boolean zIsDenied = isDenied(str, permitResult.resultType);
        if (shouldInvokeImmediatelyWhenDenied()) {
            if (zIsDenied) {
                TransmitHandler transmitHandler = new TransmitHandler(this.mLooper);
                QmiHandler.setName2(transmitHandler, "AbsPermitListener_onResult");
                transmitHandler.post(new Runnable() { // from class: com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AbsPermitListener absPermitListener = AbsPermitListener.this;
                        absPermitListener.onDenied(absPermitListener.mResultList);
                    }
                });
                return true;
            }
        } else if (zIsDenied) {
            this.mAnyPermissionDenied = true;
        }
        if (!this.mPermissions.isEmpty()) {
            return false;
        }
        if (this.mAnyPermissionDenied) {
            TransmitHandler transmitHandler2 = new TransmitHandler(this.mLooper);
            QmiHandler.setName2(transmitHandler2, "AbsPermitListener_onResult");
            transmitHandler2.post(new Runnable() { // from class: com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AbsPermitListener absPermitListener = AbsPermitListener.this;
                    absPermitListener.onDenied(absPermitListener.mResultList);
                }
            });
        } else {
            TransmitHandler transmitHandler3 = new TransmitHandler(this.mLooper);
            QmiHandler.setName2(transmitHandler3, "AbsPermitListener_onResult");
            transmitHandler3.post(new Runnable() { // from class: com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AbsPermitListener.this.onGranted();
                }
            });
        }
        return true;
    }
}
