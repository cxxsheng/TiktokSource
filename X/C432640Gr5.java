package X;

import Y.ACListenerS244S0200000_9;
import Y.ACListenerS538S0100000_9;
import android.app.Activity;
import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432640Gr5 {
    public static final Keva LIZ;

    static {
        Keva repo = Keva.getRepo("template_used");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
    }

    public static void LIZIZ(String templateId, final Function1 onError, Function2 onSuccess) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        C432620Gr3.LIZ(CollectionsKt__CollectionsKt.arrayListOf(new C368470EPy(Long.parseLong(templateId), 1)), 1, false, new ALambdaS482S0200000_9(onError, (Function1<? super String, Unit>) onSuccess, (Function2<? super String, ? super Music, Unit>) 151), new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.cutsamemv.helper.TemplateUtil$queryTemplateDetail$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                onError.invoke("[queryTemplateDetail] it.stackTraceToString()");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(Activity activity, NewMvItem item, Function0 function0, final Function0 function02) {
        String extra;
        Object objCreateFailure;
        List<C1113670eyg> listLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(item, "item");
        CutsameDataItem cutsameDataItem = item.getCutsameDataItem();
        Object obj = null;
        if (cutsameDataItem != null) {
            extra = cutsameDataItem.getExtra();
        } else {
            extra = null;
        }
        try {
            objCreateFailure = (C432680Gr9) C2325508x8.LIZ(extra, C432680Gr9.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.cut.h.tem16", "patemex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C432680Gr9 c432680Gr9 = (C432680Gr9) obj;
        if (c432680Gr9 != null && (listLIZIZ = c432680Gr9.LIZIZ()) != null) {
            boolean z = false;
            for (C1113670eyg c1113670eyg : listLIZIZ) {
                boolean zLIZ = C1099180ebJ.LIZ(c1113670eyg.LIZLLL());
                if (c1113670eyg.LJIIIIZZ() || c1113670eyg.LIZIZ() != 0 || (c1113670eyg.LIZLLL().length() > 0 && !zLIZ)) {
                    z = true;
                }
            }
            if (z) {
                if (!LIZ.getBoolean(String.valueOf(item.getId()), false)) {
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZIZ = activity.getResources().getString(R.string.__res_0x7f118bbc);
                    c1drd.LIZ.LIZ = activity.getResources().getString(R.string.__res_0x7f117ae6);
                    c1drd.LIZ(activity.getResources().getString(R.string.__res_0x7f110cca), new ACListenerS538S0100000_9(function02, 12));
                    c1drd.LIZIZ(activity.getResources().getString(R.string.__res_0x7f110390), new ACListenerS244S0200000_9(item, function0, 2));
                    c1drd.LIZ.LJIJJLI = new DialogInterface.OnCancelListener() { // from class: X.0Gr6
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    };
                    CreativeStyleDialogFactory.LIZ(activity, 1413, c1drd).show();
                    return;
                }
            }
        }
        function0.invoke();
    }
}
