package X;

import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Observable;
import java.util.Observer;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0HfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450960HfX implements Observer {
    public final /* synthetic */ long a;
    public final /* synthetic */ Ref.LongRef b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Ref.ObjectRef d;
    public final /* synthetic */ Ref.ObjectRef e;
    public final /* synthetic */ Ref.ObjectRef f;
    public final /* synthetic */ Ref.LongRef g;
    public final /* synthetic */ C451140Hfp h;
    public final /* synthetic */ Ref.ObjectRef i;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (obj != null) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onNotificationSettingsPageJump]isInBackGround:");
            sb.append(zBooleanValue);
            sb.append(" topActivity：");
            C451230Hfy c451230HfyLIZ = C451230Hfy.LIZ();
            Intrinsics.checkExpressionValueIsNotNull(c451230HfyLIZ, "SysDialogActivityLifecycleObserver.getIns()");
            sb.append(c451230HfyLIZ.getTopActivity());
            C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onNotificationSettingsPageJump]success to settings page,timeCost:");
                sb2.append(j);
                sb2.append(",toSettingsPageTime:");
                sb2.append(this.b.element);
                C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb2));
                Ref.LongRef longRef = this.b;
                if (longRef.element == 0 && j < this.c) {
                    longRef.element = jCurrentTimeMillis;
                    PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
                    String string = this.d.element.toString();
                    T t2 = this.e.element;
                    if (t2 != 0) {
                        int iIntValue = ((Integer) t2).intValue();
                        T t3 = this.f.element;
                        if (t3 != 0) {
                            int iIntValue2 = ((Integer) t3).intValue();
                            permissionBootEventServiceImpl.getClass();
                            PermissionBootEventServiceImpl.LJI(1, iIntValue, iIntValue2, string);
                            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HfY
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (this.a.g.element == 0) {
                                        C0HZA.LJIIIZ("PermissionBootEventServiceImpl", "[onNotificationSettingsPageJump]returnAppPage timeout,delete observer");
                                        C451230Hfy.LIZ().deleteObserver(this.a);
                                        PermissionBootEventServiceImpl permissionBootEventServiceImpl2 = PermissionBootEventServiceImpl.LIZ;
                                        String string2 = this.a.d.element.toString();
                                        int iLIZLLL = ToolUtils.LIZLLL(C0HAY.LIZ);
                                        C450960HfX c450960HfX = this.a;
                                        long j2 = c450960HfX.h.LIZLLL;
                                        T t4 = c450960HfX.e.element;
                                        if (t4 != 0) {
                                            int iIntValue3 = ((Integer) t4).intValue();
                                            T t5 = this.a.f.element;
                                            if (t5 != 0) {
                                                int iIntValue4 = ((Integer) t5).intValue();
                                                permissionBootEventServiceImpl2.getClass();
                                                PermissionBootEventServiceImpl.LJFF(iLIZLLL, 0, iIntValue3, iIntValue4, j2, string2);
                                                return;
                                            }
                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                                        }
                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                                    }
                                }
                            }, this.h.LIZLLL);
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                return;
            }
            T t4 = this.i.element;
            C451230Hfy c451230HfyLIZ2 = C451230Hfy.LIZ();
            Intrinsics.checkExpressionValueIsNotNull(c451230HfyLIZ2, "SysDialogActivityLifecycleObserver.getIns()");
            if (!Intrinsics.areEqual(t4, c451230HfyLIZ2.getTopActivity())) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[onNotificationSettingsPageJump]to foreground,toSettingsPageTime:");
            sb3.append(this.b.element);
            C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb3));
            if (this.b.element <= 0) {
                return;
            }
            Ref.LongRef longRef2 = this.g;
            if (longRef2.element != 0) {
                return;
            }
            longRef2.element = System.currentTimeMillis();
            long j2 = this.g.element - this.b.element;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[onNotificationSettingsPageJump]success back app,timeCost:");
            sb4.append(j2);
            sb4.append(",deleteObserver");
            C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb4));
            C451230Hfy.LIZ().deleteObserver(this);
            PermissionBootEventServiceImpl permissionBootEventServiceImpl2 = PermissionBootEventServiceImpl.LIZ;
            String string2 = this.d.element.toString();
            int iLIZLLL = ToolUtils.LIZLLL(C0HAY.LIZ);
            T t5 = this.e.element;
            if (t5 != 0) {
                int iIntValue3 = ((Integer) t5).intValue();
                T t6 = this.f.element;
                if (t6 != 0) {
                    int iIntValue4 = ((Integer) t6).intValue();
                    permissionBootEventServiceImpl2.getClass();
                    PermissionBootEventServiceImpl.LJFF(iLIZLLL, 1, iIntValue3, iIntValue4, j2, string2);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C450960HfX(long j, Ref.LongRef longRef, long j2, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.LongRef longRef2, C451140Hfp c451140Hfp, Ref.ObjectRef objectRef4) {
        this.a = j;
        this.b = longRef;
        this.c = j2;
        this.d = objectRef;
        this.e = objectRef2;
        this.f = objectRef3;
        this.g = longRef2;
        this.h = c451140Hfp;
        this.i = objectRef4;
    }
}
