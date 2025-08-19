package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973930bLI extends AbstractC973910bLG {
    public final C977220bQb LIZIZ;
    public boolean LIZJ;

    public C973930bLI(C977220bQb pagePerfContext) {
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        this.LIZIZ = pagePerfContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GuessLikeLynxCard LIZ(Context context, String scene, TriggerAction triggerAction, String url) {
        TemplateData templateData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        Intrinsics.checkNotNullParameter(url, "url");
        GuessLikeLynxCard guessLikeLynxCard = new GuessLikeLynxCard(scene);
        C977220bQb pagePerfContext = this.LIZIZ;
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        guessLikeLynxCard.q = pagePerfContext;
        TemplateData templateData2 = null;
        if (this.LIZJ) {
            try {
                String cardData = C973490bKa.LIZ(url, scene);
                Intrinsics.checkNotNullParameter(cardData, "cardData");
                TemplateData templateDataFromString = TemplateData.fromString(cardData);
                Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
                new LinkedHashMap();
                Boolean bool = Boolean.TRUE;
                templateDataFromString.put("is_preload", bool);
                templateDataFromString.put("is_saas", bool);
                Result.m1866constructorimpl(templateDataFromString);
                templateData = templateDataFromString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.pre1.saa12", "dopre", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                templateData = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(templateData)) {
                templateData2 = templateData;
            }
            templateData2 = templateData2;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        guessLikeLynxCard.LJFF(context, uri, templateData2, false, true);
        return guessLikeLynxCard;
    }
}
