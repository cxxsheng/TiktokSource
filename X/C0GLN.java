package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0GLN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLN implements InterfaceC429680GmJ {
    public final /* synthetic */ C0GLO a;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public C0GLN(C0GLO c0glo) {
        this.a = c0glo;
    }

    @Override // X.InterfaceC429680GmJ
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Effect effect;
        ArrayList<String> stringArrayListExtra;
        String effect_id;
        String effectId;
        AICreationEditModel aiCreationEditModel;
        String aigcFromGroupId;
        Effect effect2;
        Effect effect3;
        String aigcFromGroupId2;
        AICreationEditModel aiCreationEditModel2;
        Effect effect4;
        C418330GLs c418330GLsLIZLLL;
        C694510R5y<C418330GLs> c694510R5y;
        C694510R5y<C418330GLs> c694510R5y2;
        Effect effect5;
        String effect_id2 = null;
        if (i == 100) {
            if (i2 == 101) {
                if (intent != null) {
                    effect = (Effect) intent.getParcelableExtra("ai_creation_create_effect");
                } else {
                    effect = null;
                }
                if (!(effect instanceof Effect)) {
                    effect = null;
                }
                if (intent != null) {
                    stringArrayListExtra = intent.getStringArrayListExtra("ai_creation_create_keywords");
                } else {
                    stringArrayListExtra = null;
                }
                if (effect != null) {
                    C0GLO c0glo = this.a;
                    Effect effect6 = new Effect(effect);
                    c0glo.d.setEffect(effect6);
                    c0glo.d.setEffectListString(effect6.getEffect_id());
                    c0glo.d.setTemplateId(effect6.getEffect_id());
                    c0glo.d.setCustomizedKeywords(stringArrayListExtra);
                    c0glo.d.setAigcCreateWay("video_edit_page_tray");
                    AICreationEditModel aiCreationEditModel3 = c0glo.d.getAiCreationEditModel();
                    if (aiCreationEditModel3 != null) {
                        aiCreationEditModel3.setPreloadCount(null);
                    }
                    AICreationEditModel aiCreationEditModel4 = c0glo.d.getAiCreationEditModel();
                    if (aiCreationEditModel4 != null) {
                        aiCreationEditModel4.setMaxCount(null);
                    }
                    String effect_id3 = effect.getEffect_id();
                    Effect currentEffect = c0glo.getCurrentEffect();
                    if (currentEffect != null) {
                        effect_id = currentEffect.getEffect_id();
                    } else {
                        effect_id = null;
                    }
                    c0glo.z = Intrinsics.areEqual(effect_id3, effect_id);
                    UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                    EditPageSlideEffectMobModel editPageSlideEffectMobModel = c0glo.d;
                    if (editPageSlideEffectMobModel != null && (effect5 = editPageSlideEffectMobModel.getEffect()) != null) {
                        effectId = effect5.getEffectId();
                    } else {
                        effectId = null;
                    }
                    if (UnifyAIGCEffectConfig.LJIJJLI(effectId) && (effect3 = c0glo.d.getEffect()) != null && C418540GMn.LJJJJIZL(effect3)) {
                        AICreationEditModel aiCreationEditModel5 = c0glo.d.getAiCreationEditModel();
                        if (aiCreationEditModel5 != null) {
                            aiCreationEditModel5.setCurRecommendMobModel(C2318591FiY.LIZIZ());
                        }
                        c0glo.getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
                        if (!C0GUF.LIZJ.LIZ() && (effect4 = c0glo.d.getEffect()) != null && C418080GKt.LIZIZ(effect4)) {
                            C418330GLs c418330GLs = new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, C2274291DtI.LJ(c0glo).getResources().getString(R.string.__res_0x7f11b4ef), (String) null, (String) null, (UnifyAIGCEditLoadingRetryState) null, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, (C416920GGh) null, 2041);
                            C680160QfL c680160QfL = c0glo.j;
                            KProperty<?>[] kPropertyArr = C0GLO.I;
                            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent = (UnifyAIGCEditLoadingUIComponent) c680160QfL.getValue(c0glo, kPropertyArr[3]);
                            if (unifyAIGCEditLoadingUIComponent == null || (c694510R5y2 = unifyAIGCEditLoadingUIComponent.C) == null || (c418330GLsLIZLLL = c694510R5y2.LIZLLL()) == null) {
                                c418330GLsLIZLLL = c418330GLs;
                            }
                            UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent2 = (UnifyAIGCEditLoadingUIComponent) c0glo.j.getValue(c0glo, kPropertyArr[3]);
                            if (unifyAIGCEditLoadingUIComponent2 != null && (c694510R5y = unifyAIGCEditLoadingUIComponent2.C) != null) {
                                UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay = c418330GLs.LIZ;
                                if (unifyAIGCLoadingSceneDisplay == null) {
                                    unifyAIGCLoadingSceneDisplay = c418330GLsLIZLLL.LIZ;
                                }
                                AIGCLoadingEnum aIGCLoadingEnum = c418330GLs.LIZIZ;
                                if (aIGCLoadingEnum == null) {
                                    aIGCLoadingEnum = c418330GLsLIZLLL.LIZIZ;
                                }
                                String str = c418330GLs.LIZJ;
                                if (str == null) {
                                    str = c418330GLsLIZLLL.LIZJ;
                                }
                                UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = c418330GLs.LJFF;
                                if (unifyAIGCEditLoadingRetryState == null) {
                                    unifyAIGCEditLoadingRetryState = c418330GLsLIZLLL.LJFF;
                                }
                                AigcClickType aigcClickType = c418330GLs.LJI;
                                if (aigcClickType == null) {
                                    aigcClickType = c418330GLsLIZLLL.LJI;
                                }
                                AICreationTaskInfo aICreationTaskInfo = c418330GLs.LJII;
                                if (aICreationTaskInfo == null) {
                                    aICreationTaskInfo = c418330GLsLIZLLL.LJII;
                                }
                                Function0<Unit> function0 = c418330GLs.LJIIIIZZ;
                                if (function0 == null) {
                                    function0 = c418330GLsLIZLLL.LJIIIIZZ;
                                }
                                C417830GJu.LIZ(c694510R5y, C418330GLs.LIZ(c418330GLsLIZLLL, unifyAIGCLoadingSceneDisplay, aIGCLoadingEnum, str, unifyAIGCEditLoadingRetryState, aigcClickType, aICreationTaskInfo, function0, null, 1560));
                            }
                            return true;
                        }
                        if (c0glo.z && (aiCreationEditModel2 = c0glo.d.getAiCreationEditModel()) != null) {
                            aiCreationEditModel2.setSameEffectSlot(Boolean.valueOf(c0glo.z));
                        }
                        AICreationEditModel aiCreationEditModel6 = c0glo.d.getAiCreationEditModel();
                        if (aiCreationEditModel6 != null) {
                            aiCreationEditModel6.setAigcFromGroupId(C1289670jYY.LIZIZ());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("update from_group_id when queue:  ");
                        AICreationEditModel aiCreationEditModel7 = c0glo.d.getAiCreationEditModel();
                        if (aiCreationEditModel7 != null) {
                            aigcFromGroupId2 = aiCreationEditModel7.getAigcFromGroupId();
                        } else {
                            aigcFromGroupId2 = null;
                        }
                        sb.append(aigcFromGroupId2);
                        StringBuilderCache.release(sb);
                    } else if (C417890GKa.LIZ(c0glo.d.getEffect()) && C418080GKt.LIZ(effect6) && ((aiCreationEditModel = c0glo.d.getAiCreationEditModel()) == null || aiCreationEditModel.getAiCreationQueueInfo() == null)) {
                        AICreationEditModel aiCreationEditModel8 = c0glo.d.getAiCreationEditModel();
                        if (aiCreationEditModel8 != null) {
                            aiCreationEditModel8.setCurRecommendMobModel(C2318591FiY.LIZIZ());
                        }
                        String draftDirFilePath = c0glo.getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
                        if (!C0GUF.LIZJ.LIZ() && (effect2 = c0glo.d.getEffect()) != null && C418080GKt.LIZIZ(effect2)) {
                            InterfaceC418200GLf interfaceC418200GLf = (InterfaceC418200GLf) c0glo.i.getValue(c0glo, C0GLO.I[2]);
                            if (interfaceC418200GLf != null) {
                                interfaceC418200GLf.ub0(draftDirFilePath, QueueState.CountLimit);
                            }
                            return true;
                        }
                        InterfaceC418200GLf interfaceC418200GLf2 = (InterfaceC418200GLf) c0glo.i.getValue(c0glo, C0GLO.I[2]);
                        if (interfaceC418200GLf2 != null) {
                            interfaceC418200GLf2.ub0(draftDirFilePath, QueueState.Waiting);
                        }
                        AICreationEditModel aiCreationEditModel9 = c0glo.d.getAiCreationEditModel();
                        if (aiCreationEditModel9 != null) {
                            aiCreationEditModel9.setAiCreationQueueInfo(new AICreationQueueInfo(true, 0, "", 60000L, null, 0L, "", null, "", "", 0, null));
                        }
                        AICreationEditModel aiCreationEditModel10 = c0glo.d.getAiCreationEditModel();
                        if (aiCreationEditModel10 != null) {
                            aiCreationEditModel10.setAigcFromGroupId(C1289670jYY.LIZIZ());
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("update from_group_id when queue:  ");
                        AICreationEditModel aiCreationEditModel11 = c0glo.d.getAiCreationEditModel();
                        if (aiCreationEditModel11 != null) {
                            aigcFromGroupId = aiCreationEditModel11.getAigcFromGroupId();
                        } else {
                            aigcFromGroupId = null;
                        }
                        sb2.append(aigcFromGroupId);
                        StringBuilderCache.release(sb2);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onActivityResult: currentEffectId = ");
                    Effect currentEffect2 = c0glo.getCurrentEffect();
                    if (currentEffect2 != null) {
                        effect_id2 = currentEffect2.getEffect_id();
                    }
                    sb3.append(effect_id2);
                    sb3.append(", new effect id = ");
                    sb3.append(effect.getEffect_id());
                    sb3.append(", needRefresh = ");
                    sb3.append(c0glo.z);
                    StringBuilderCache.release(sb3);
                    c0glo.v = true;
                    c0glo.r = true;
                    c0glo.l.LJI(new Pair<>(effect6, Boolean.valueOf(c0glo.z)));
                }
                this.a.w.clear();
                return true;
            }
        } else {
            if (i == 100) {
            }
            return false;
        }
        if (i2 == 102) {
            C0GLO c0glo2 = this.a;
            c0glo2.r = true;
            c0glo2.l.LJI(null);
            this.a.w.clear();
            return true;
        }
        return false;
    }
}
