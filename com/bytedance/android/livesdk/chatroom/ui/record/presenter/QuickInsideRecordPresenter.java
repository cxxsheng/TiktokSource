package com.bytedance.android.livesdk.chatroom.ui.record.presenter;

import X.AbstractC1959207f9;
import X.AnonymousClass0701;
import X.C1718006hL;
import X.C1792890weC;
import X.C1792960weJ;
import X.C21733219up;
import X.C644620PAb;
import X.C903740ZQr;
import X.InterfaceC1772706qA;
import X.InterfaceC1959607fD;
import X.InterfaceC1960607fN;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.ui.record.VSVideoDataPushThread;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickRecordWidget;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS27S0102000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class QuickInsideRecordPresenter extends AbstractC1959207f9 implements InterfaceC1960607fN {
    public final IRoom k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public int f6364m;
    public C1792890weC n;
    public VSVideoDataPushThread o;

    @Override // X.InterfaceC1770506po
    public final void onStop() {
        IQuickRecordPopupWindow iQuickRecordPopupWindow = this.f;
        if (iQuickRecordPopupWindow != null) {
            iQuickRecordPopupWindow.dismiss();
        }
    }

    @Override // X.AbstractC1959207f9, X.C0ZYR
    public final void LIZJ() {
        super.LIZJ();
        C1792890weC c1792890weC = this.n;
        if (c1792890weC != null) {
            C1792960weJ.LJFF.set(false);
            CopyOnWriteArrayList<C644620PAb> copyOnWriteArrayList = c1792890weC.x;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
            c1792890weC.v.set(false);
        }
        if (this.o != null) {
            C1792960weJ.LJFF.set(false);
        }
    }

    @Override // X.AbstractC1959207f9
    public final void LJII(long j) {
        IPlayerProgressService iPlayerProgressServiceLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        String nickName;
        IRoom iRoom;
        IBaseUser owner;
        InterfaceC1772706qA interfaceC1772706qA = (InterfaceC1772706qA) VSScopeUtil.INSTANCE.provideService(InterfaceC1772706qA.class);
        if (interfaceC1772706qA != null && (iPlayerProgressServiceLIZ = interfaceC1772706qA.LIZ(this.b)) != null) {
            C1718006hL c1718006hLProvideContext = iPlayerProgressServiceLIZ.provideContext(this.b);
            if (c1718006hLProvideContext != null && Intrinsics.areEqual(c1718006hLProvideContext.b, Boolean.FALSE)) {
                ToastUtil.centerToast("播放后即可录屏");
            } else {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.c, iArr);
                Context context = this.a;
                if ((context instanceof Activity) && context != null) {
                    InterfaceC1959607fD interfaceC1959607fDLJIIZILJ = AnonymousClass0701.LJIIZILJ();
                    Activity activity2 = (Activity) this.a;
                    DataCenter dataCenter = this.b;
                    if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || (owner = iRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
                        nickName = "";
                    }
                    this.f = interfaceC1959607fDLJIIZILJ.LJII(activity2, nickName);
                }
                IQuickRecordPopupWindow iQuickRecordPopupWindow = this.f;
                if (iQuickRecordPopupWindow != null) {
                    iQuickRecordPopupWindow.setDismissListener(new ALambdaS887S0100000_3(this, 535));
                }
                IQuickRecordPopupWindow iQuickRecordPopupWindow2 = this.f;
                if (iQuickRecordPopupWindow2 != null) {
                    Context context2 = this.a;
                    if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (window = activity.getWindow()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                    }
                    iQuickRecordPopupWindow2.showAtLocation(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0, iArr[0], iArr[1]);
                }
                LJIIIIZZ(ILiveRecordService.RecordStatus.RECORDING);
                this.n = new C1792890weC(this);
                this.o = new VSVideoDataPushThread(this.b);
                DataCenter dataCenter2 = this.b;
                if (dataCenter2 != null) {
                    dataCenter2.get("live_render_view_params", (String) null);
                }
                LJIIIZ(false);
                ALogger.i("QuickRecordBasePresenter", "开启音频数据回调");
                ILivePlayerClient iLivePlayerClientCurrentClient = AnonymousClass0701.LJIILL().currentClient();
                if (iLivePlayerClientCurrentClient != null) {
                    iLivePlayerClientCurrentClient.setAudioProcessor(this, false);
                }
            }
        }
        this.l = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008b  */
    @Override // X.InterfaceC1960607fN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r18, java.lang.String r19, java.lang.String r20) {
        /*
            r17 = this;
            com.bytedance.android.livesdkapi.depend.live.ILiveRecordService$RecordStatus r0 = com.bytedance.android.livesdkapi.depend.live.ILiveRecordService.RecordStatus.FINISH
            r12 = r17
            r12.LJIIIIZZ(r0)
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            long r0 = r12.l
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "click_time"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r11 = 0
            r2[r11] = r0
            java.lang.String r4 = "is_success"
            java.lang.String r10 = "0"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r10)
            r9 = 1
            r2[r9] = r0
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r2)
            r15 = r19
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            java.lang.String r2 = "1"
            if (r0 != 0) goto L8b
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            if (r0 != 0) goto L8b
            java.io.File r1 = new java.io.File
            r1.<init>(r15)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L8b
            long r7 = r1.length()
            r5 = 0
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L8b
            X.0IES r1 = new X.0IES
            kotlin.Lazy r0 = r12.h
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.handler.WeakHandler r0 = (com.bytedance.android.livesdkapi.depend.handler.WeakHandler) r0
            r1.<init>(r0)
            java.lang.String[] r0 = new java.lang.String[r9]
            r0[r11] = r15
            com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook.execute(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r15)
            long r13 = r12.i
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r0 = r12.j
            if (r0 != 0) goto L80
            android.view.View r1 = r12.c
            int[] r0 = r12.g
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r1, r0)
            kotlin.jvm.internal.ALambdaS8S1100100_3 r11 = new kotlin.jvm.internal.ALambdaS8S1100100_3
            r16 = 1
            r11.<init>(r12, r13, r15, r16)
            X.C903740ZQr.LIZ(r11)
        L80:
            r3.put(r4, r2)
        L83:
            X.07f1 r0 = X.AnonymousClass0701.LJIIL()
            r0.logQuickRecordTaskFinish(r3)
            return
        L8b:
            r3.put(r4, r10)
            r5 = r20
            if (r5 != 0) goto Lf0
            java.lang.String r1 = ""
        L94:
            java.lang.String r0 = "error_msg"
            r3.put(r0, r1)
            java.lang.String r1 = "error_code"
            r4 = r18
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r3.put(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            if (r0 == 0) goto Lee
            r1 = r2
        Lab:
            java.lang.String r0 = "path_is_empty"
            r3.put(r0, r1)
            android.view.View r1 = r12.c
            if (r1 == 0) goto Lbc
            X.07fI r0 = new X.07fI
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        Lbc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "录制失败 失败原因:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " 错误码:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " 路径是否为空:"
            r1.append(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            if (r0 == 0) goto Ldc
            r10 = r2
        Ldc:
            r1.append(r10)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "QuickRecordBasePresenter"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            java.lang.String r0 = "录制失败，请稍后再试"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L83
        Lee:
            r1 = r10
            goto Lab
        Lf0:
            r1 = r5
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.record.presenter.QuickInsideRecordPresenter.LIZIZ(int, java.lang.String, java.lang.String):void");
    }

    @Override // X.AbstractC1959207f9, X.C0ZYR
    public final void LJ(ByteBuffer[] byteBufferArr, int i, long j) {
        super.LJ(byteBufferArr, i, j);
        int i2 = 0;
        if (byteBufferArr != null && byteBufferArr.length != 0) {
            int i3 = this.f6364m;
            if (byteBufferArr != null && i >= 1) {
                if (i3 == 1 && (byteBufferArr.length < 1 || byteBufferArr[0] == null)) {
                    return;
                }
                if (i3 == 2 && (byteBufferArr.length < 2 || byteBufferArr[0] == null || byteBufferArr[1] == null)) {
                    return;
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3 * i * 2);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                byteBufferAllocate.order(byteOrder);
                byteBufferAllocate.clear();
                if (i3 == 1) {
                    ByteBuffer byteBuffer = byteBufferArr[0];
                    byteBuffer.order(byteOrder);
                    do {
                        C21733219up.LIZ(byteBuffer, byteBufferAllocate);
                        i2++;
                    } while (i2 < i);
                } else if (i3 == 2) {
                    ByteBuffer byteBuffer2 = byteBufferArr[0];
                    ByteBuffer byteBuffer3 = byteBufferArr[1];
                    byteBuffer2.order(byteOrder);
                    byteBuffer3.order(byteOrder);
                    do {
                        C21733219up.LIZ(byteBuffer2, byteBufferAllocate);
                        C21733219up.LIZ(byteBuffer3, byteBufferAllocate);
                        i2++;
                    } while (i2 < i);
                }
                byteBufferAllocate.rewind();
                byte[] bArr = new byte[byteBufferAllocate.remaining()];
                byteBufferAllocate.get(bArr);
                C1792890weC c1792890weC = this.n;
                if (c1792890weC == null) {
                    return;
                }
                C644620PAb c644620PAb = new C644620PAb(bArr, i, j);
                if (!C1792960weJ.LJFF.get()) {
                    return;
                }
                System.currentTimeMillis();
                CopyOnWriteArrayList<C644620PAb> copyOnWriteArrayList = c1792890weC.x;
                if (copyOnWriteArrayList == null) {
                    return;
                }
                copyOnWriteArrayList.add(c644620PAb);
            }
        }
    }

    @Override // X.AbstractC1959207f9, X.C0ZYR
    public final void LIZLLL(int i, int i2, int i3, int i4) {
        super.LIZLLL(i, i2, i3, i4);
        C1792890weC c1792890weC = this.n;
        if (c1792890weC != null) {
            c1792890weC.C = i;
            c1792890weC.D = i2;
        }
        LJIIIIZZ(ILiveRecordService.RecordStatus.RECORDING);
        this.f6364m = i2;
        C903740ZQr.LIZ(new ALambdaS27S0102000_3(this, i, i2, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickInsideRecordPresenter(Context context, DataCenter dataCenter, View anchorView, IRoom iRoom, boolean z, LandscapeQuickRecordWidget listener) {
        super(context, dataCenter, anchorView, z, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = iRoom;
        this.f6364m = 2;
    }
}
