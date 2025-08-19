package X;

import O.O;
import Y.AObjectS164S0100000_26;
import android.animation.ValueAnimator;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.SearchComponentContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.lang.reflect.Field;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163330gGm implements InterfaceC1162390gFG {
    public static final /* synthetic */ int LIZLLL = 0;
    public final SearchComponentContext LIZ;
    public final InterfaceC1163310gGk LIZIZ;
    public final boolean LIZJ;

    @Override // X.InterfaceC1162390gFG
    public final void onPause() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onResume() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStart() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void onStop() {
    }

    @Override // X.InterfaceC1162390gFG
    public final void unBind() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        LIZIZ(1.0f);
    }

    @Override // X.InterfaceC1162390gFG
    public final void onBind() {
        if (Build.VERSION.SDK_INT >= 30) {
            this.LIZIZ.Xf0(this.LIZ.LIZIZ, new AObjectS164S0100000_26(this, 152));
        }
    }

    public final void LIZIZ(float f) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            Field[] declaredFields = ValueAnimator.class.getDeclaredFields();
            Intrinsics.checkNotNull(declaredFields);
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Field field = declaredFields[i];
                if (Intrinsics.areEqual(field.getName(), "sDurationScale")) {
                    field.setAccessible(true);
                    field.set(ValueAnimator.class, Float.valueOf(f));
                    break;
                }
                i++;
            }
            ((NextLiveData) this.LIZ.LIZLLL().j.getValue()).setValue(Float.valueOf(f));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ke.str.key6", "seani1sca1", "java/lang/Exception", ProfileManager.VERSION);
            String msg = O.C("setAnimScale fail as ", e.getMessage());
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1181120gjT.LIZJ("search_keyboard", msg, null);
        }
    }

    public final void LIZ(C1163320gGl c1163320gGl, float f) {
        int i = C0UI6.LIZ[c1163320gGl.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LIZIZ(1.0f);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        LIZIZ(f);
    }

    public C1163330gGm(SearchComponentContext context, InterfaceC1163310gGk component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = context;
        this.LIZIZ = component;
        SearchEnterParam searchEnterParam = context.LIZIZ().a;
        boolean z = false;
        if (searchEnterParam != null && searchEnterParam.isPassiveSearch()) {
            z = true;
        }
        this.LIZJ = z;
    }
}
