package Y;

import X.AbstractC1373430lje;
import X.C1373420ljd;
import X.C1776250wDM;
import X.C1G59;
import X.C204921150i;
import X.C541410L5c;
import X.InterfaceC418070GKs;
import X.InterfaceC418100GKv;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.inspire.detail.feed.RecordInspireDetailInfoModule;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerGuideComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditMainComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AObserverS241S0100000_9 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObserverS241S0100000_9(Object obj, Observer<Pair<AbstractC1373430lje, UIAreaManagerReason>> observer) {
        this.$t = observer;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObserverS241S0100000_9 aObserverS241S0100000_9, Object obj) {
        ((Number) obj).intValue();
        RecordInspireDetailInfoModule.AnonymousClass1 anonymousClass1 = (RecordInspireDetailInfoModule.AnonymousClass1) aObserverS241S0100000_9.l0;
        anonymousClass1.V(anonymousClass1.k, anonymousClass1.l);
    }

    public static final void onChanged$3(AObserverS241S0100000_9 aObserverS241S0100000_9, Object obj) {
        Pair t2 = (Pair) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (t2.getSecond() != UIAreaManagerReason.FirstActive) {
            ((Observer) aObserverS241S0100000_9.l0).onChanged(t2);
        }
    }

    public static final void onChanged$0(AObserverS241S0100000_9 aObserverS241S0100000_9, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) it.getSecond()).intValue() != 1) {
            int i = C541410L5c.LIZ;
            C541410L5c.LIZ(((RecordInspireDetailInfoModule.AnonymousClass1) aObserverS241S0100000_9.l0).i, false);
        }
    }

    public static final void onChanged$2(AObserverS241S0100000_9 aObserverS241S0100000_9, Object obj) {
        String template_id;
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) obj;
        if (StringExtKt.isNotNullOrEmpty(((AigcTemplateAsyncComponent) aObserverS241S0100000_9.l0).f13175t) && cKGenericTemplateModel != null && (template_id = cKGenericTemplateModel.getTemplate_id()) != null && StringExtKt.isNotNullOrEmpty(template_id) && !Intrinsics.areEqual(((AigcTemplateAsyncComponent) aObserverS241S0100000_9.l0).f13175t, cKGenericTemplateModel.getTemplate_id())) {
            ((AigcTemplateAsyncComponent) aObserverS241S0100000_9.l0).B0(AigcClickType.CANCEL);
        }
    }

    public static final void onChanged$7(AObserverS241S0100000_9 aObserverS241S0100000_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderFirstFrame observe: hasCode=");
        sb.append(((C204921150i) aObserverS241S0100000_9.l0).hashCode());
        campaignLogger.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb));
        ((C204921150i) aObserverS241S0100000_9.l0).W();
    }

    public static final void onChanged$8(AObserverS241S0100000_9 aObserverS241S0100000_9, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumePlayInContinue observe: hasCode=");
        sb.append(((C204921150i) aObserverS241S0100000_9.l0).hashCode());
        campaignLogger.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb));
        ((C204921150i) aObserverS241S0100000_9.l0).W();
    }

    public static final void onChanged$4(AObserverS241S0100000_9 aObserverS241S0100000_9, Object obj) {
        Effect effectLJJIIZI;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Object first = pair.getFirst();
        InterfaceC418100GKv interfaceC418100GKv = ((UnifyAIGCEditMainComponent) aObserverS241S0100000_9.l0).u;
        if (interfaceC418100GKv != null && (interfaceC418100GKv instanceof InterfaceC418070GKs)) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showBottomSlipStickerView observe visibility: ");
            sb.append(first);
            sb.append(", currentEffect: ");
            EditPageSlideEffectMobModel editPageSlideEffectMobModelA0 = ((UnifyAIGCEditMainComponent) aObserverS241S0100000_9.l0).A0();
            if (editPageSlideEffectMobModelA0 != null) {
                effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(editPageSlideEffectMobModelA0);
            } else {
                effectLJJIIZI = null;
            }
            sb.append(effectLJJIIZI);
            C1G59.LJII(c1776250wDM, "main_aigc_unify", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(first, C1373420ljd.LIZ)) {
                InterfaceC418100GKv interfaceC418100GKv2 = ((UnifyAIGCEditMainComponent) aObserverS241S0100000_9.l0).u;
                Intrinsics.checkNotNull(interfaceC418100GKv2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationApi2");
                ((InterfaceC418070GKs) interfaceC418100GKv2).rD(true);
            } else {
                InterfaceC418100GKv interfaceC418100GKv3 = ((UnifyAIGCEditMainComponent) aObserverS241S0100000_9.l0).u;
                Intrinsics.checkNotNull(interfaceC418100GKv3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationApi2");
                ((InterfaceC418070GKs) interfaceC418100GKv3).rD(false);
            }
        }
    }

    public static final void onChanged$5(AObserverS241S0100000_9 aObserverS241S0100000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Object first = pair.getFirst();
        if (!((InfiniAICreationComponent) aObserverS241S0100000_9.l0).F0()) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showSlideSlipStickerView observe visibility:");
            sb.append(first);
            sb.append(", currentEffect=");
            sb.append(((InfiniAICreationComponent) aObserverS241S0100000_9.l0).D);
            C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(first, C1373420ljd.LIZ)) {
                InfiniAICreationComponent infiniAICreationComponent = (InfiniAICreationComponent) aObserverS241S0100000_9.l0;
                if (infiniAICreationComponent.x || infiniAICreationComponent.D != null) {
                    infiniAICreationComponent.Cc(-1, "", true, false);
                    return;
                }
            }
            ((InfiniAICreationComponent) aObserverS241S0100000_9.l0).Cc(-1, "", false, false);
        }
    }

    public static final void onChanged$6(AObserverS241S0100000_9 aObserverS241S0100000_9, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Object first = pair.getFirst();
        InfiniAIStickerGuideComponent infiniAIStickerGuideComponent = (InfiniAIStickerGuideComponent) aObserverS241S0100000_9.l0;
        if (infiniAIStickerGuideComponent.b.isAdded(infiniAIStickerGuideComponent.s0())) {
            if (Intrinsics.areEqual(first, C1373420ljd.LIZ)) {
                InfiniAIStickerGuideComponent infiniAIStickerGuideComponent2 = (InfiniAIStickerGuideComponent) aObserverS241S0100000_9.l0;
                if (infiniAIStickerGuideComponent2.g) {
                    infiniAIStickerGuideComponent2.b.show(infiniAIStickerGuideComponent2.s0());
                    return;
                }
            }
            InfiniAIStickerGuideComponent infiniAIStickerGuideComponent3 = (InfiniAIStickerGuideComponent) aObserverS241S0100000_9.l0;
            infiniAIStickerGuideComponent3.b.hide(infiniAIStickerGuideComponent3.s0());
        }
    }
}
