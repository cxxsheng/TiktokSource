package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

/* renamed from: X.0HBG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HBG extends Observable implements IMethodObserver {
    public static final C0HBI h = new C0HBJ<C0HBG>() { // from class: X.0HBI
        @Override // X.C0HBJ
        public final C0HBG create(Object[] objArr) {
            return new C0HBG();
        }
    };
    public static boolean i = true;
    public static boolean j;
    public long a;
    public long b;
    public boolean c;
    public final List<ProcessEnum> d;
    public final ProcessEnum e;
    public long f;
    public long g;

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String getMethodName() {
        return "onAppStatusChanged";
    }

    public static C0HBG LIZ() {
        return h.get(new Object[0]);
    }

    public static boolean LIZLLL() {
        if (!j) {
            return !C441120HBj.LIZIZ().LIZLLL();
        }
        return i;
    }

    public C0HBG() {
        C0HZA.LJI("AppStatusObserverForChildProcess", "on AppStatusObserverForChildProcess init");
        ProcessEnum processEnumLJII = ToolUtils.LJII(C0HAY.LIZ);
        this.e = processEnumLJII;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(ProcessEnum.PUSH);
        arrayList.add(ProcessEnum.SMP);
        if (arrayList.contains(processEnumLJII)) {
            C440770HAa.LIZJ().LIZLLL(new C0HBD(this));
        }
        if (!PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mEnableLazy) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HBH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CrossProcessHelper.getInstance().registerMethodObserver(this.a);
                }
            });
        }
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterBackground on ");
        sb.append(this.e);
        sb.append(" process");
        C0HZA.LJI("AppStatusObserverForChildProcess", StringBuilderCache.release(sb));
        j = true;
        i = true;
        this.a = SystemClock.uptimeMillis();
        this.b = System.currentTimeMillis();
        if (this.e == ProcessEnum.MAIN) {
            TTExecutors.getCPUThreadPool().submit(new C0HBF(this, "app_exit"));
        }
        setChanged();
        notifyObservers(Boolean.valueOf(i));
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterForeground on ");
        sb.append(this.e);
        sb.append(" process,mIsInBackGround:");
        sb.append(i);
        sb.append(" countObservers:");
        sb.append(countObservers());
        C0HZA.LJI("AppStatusObserverForChildProcess", StringBuilderCache.release(sb));
        if (i) {
            if (this.g == 0) {
                this.g = System.currentTimeMillis();
            }
            j = true;
            if (i) {
                this.f = System.currentTimeMillis();
            }
            i = false;
            this.c = true;
            if (this.e == ProcessEnum.MAIN) {
                TTExecutors.getCPUThreadPool().submit(new C0HBF(this, "app_entrance"));
            }
            setChanged();
            notifyObservers(Boolean.valueOf(i));
        }
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String onMethodCall(ProcessEnum processEnum, List list) {
        if (list != null) {
            String str = (String) list.get(0);
            if (this.e != ProcessEnum.MAIN) {
                if (TextUtils.equals("app_entrance", str)) {
                    LIZJ();
                    return null;
                }
                if (!TextUtils.equals("app_exit", str)) {
                    return null;
                }
                LIZIZ();
                return null;
            }
            if (!TextUtils.equals("get_cur_app_status", str)) {
                return null;
            }
            return String.valueOf(LIZLLL());
        }
        return null;
    }
}
