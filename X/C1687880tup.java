package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.ui.questionnaire.C2RecQuestionnaire;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.QuestionnaireStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687880tup extends AbstractC2204171B8i {
    public C2RecQuestionnaire a;

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        Context context = getPageContext().getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            if (StringExtKt.LIZIZ(C551110Lcg.LIZ(fragmentActivity).d.getValue(), aweme.getAid())) {
                View viewFindViewById = findViewById(R.id.kwc);
                if (viewFindViewById != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewFindViewById);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cv9);
                if (viewGroup == null) {
                    return;
                }
                this.a = new C2RecQuestionnaire(viewGroup, getPageContext().getScene().getValue());
                C2RecQuestionnaire c2RecQuestionnaire = this.a;
                if (c2RecQuestionnaire == null) {
                    return;
                }
                c2RecQuestionnaire.LIZ(aweme);
                return;
            }
            View viewFindViewById2 = findViewById(R.id.kwc);
            if (viewFindViewById2 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(viewFindViewById2);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        FragmentActivity fragmentActivity;
        String aid;
        View viewFindViewById;
        C2RecQuestionnaire c2RecQuestionnaire;
        QuestionnaireStruct questionnaireStruct;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            Context context = getPageContext().getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                String value = C551110Lcg.LIZ(fragmentActivity).d.getValue();
                Aweme aweme = getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (StringExtKt.LIZIZ(value, aid) && (viewFindViewById = findViewById(R.id.kwc)) != null && ViewExtensionsKt.isVisibile(viewFindViewById) && (c2RecQuestionnaire = this.a) != null) {
                    Aweme aweme2 = getAweme();
                    if (aweme2 != null) {
                        questionnaireStruct = aweme2.questionnaire;
                    } else {
                        questionnaireStruct = null;
                    }
                    c2RecQuestionnaire.LIZJ("survey_try_show", questionnaireStruct, getAweme(), null);
                }
            }
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardGone(CardContextState contextState) {
        FragmentActivity fragmentActivity;
        String aid;
        View viewFindViewById;
        C2RecQuestionnaire c2RecQuestionnaire;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            Context context = getPageContext().getContext();
            QuestionnaireStruct questionnaireStruct = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                String value = C551110Lcg.LIZ(fragmentActivity).d.getValue();
                Aweme aweme = getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (StringExtKt.LIZIZ(value, aid) && (viewFindViewById = findViewById(R.id.kwc)) != null && ViewExtensionsKt.isVisibile(viewFindViewById) && (c2RecQuestionnaire = this.a) != null) {
                    Aweme aweme2 = getAweme();
                    if (aweme2 != null) {
                        questionnaireStruct = aweme2.questionnaire;
                    }
                    c2RecQuestionnaire.LIZJ("survey_quit", questionnaireStruct, getAweme(), "slide");
                }
            }
        }
    }
}
