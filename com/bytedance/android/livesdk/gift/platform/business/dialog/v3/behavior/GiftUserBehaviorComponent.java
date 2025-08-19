package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.behavior;

import X.C923610a28;
import X.C923630a2A;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class GiftUserBehaviorComponent {
    public C923630a2A LIZ;
    public C923610a28 LIZIZ;
    public int LIZJ;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LIZLLL = "0";
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy((GiftUserBehaviorComponent$mTouchTargetField$2) new Function0<Field>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.behavior.GiftUserBehaviorComponent$mTouchTargetField$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Field invoke() {
            Object obj;
            try {
                Field declaredField = ViewGroup.class.getDeclaredField("mFirstTouchTarget");
                declaredField.setAccessible(true);
                Result.m1866constructorimpl(declaredField);
                obj = declaredField;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.v3.beh.GiftUserBehaviorComponent$mTouchTargetField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            return (Field) obj2;
        }
    });
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new Function0<Field>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.behavior.GiftUserBehaviorComponent$mTouchViewField$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Field invoke() {
            Object obj;
            Field field = (Field) this.this$0.LJII.getValue();
            Object obj2 = null;
            if (field == null) {
                return null;
            }
            try {
                Field declaredField = field.getType().getDeclaredField("child");
                declaredField.setAccessible(true);
                Result.m1866constructorimpl(declaredField);
                obj = declaredField;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.v3.beh.GiftUserBehaviorComponent$mTouchViewField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj2 = obj;
            }
            return (Field) obj2;
        }
    });
    public int LJIIIZ = 48;
    public String LJIIJ = "";
}
