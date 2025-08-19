package X;

import X.C1776250wDM;
import X.C1G59;
import android.content.Intent;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationMultipleStylesSlotModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationSlotState;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS103S0201000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLM implements InterfaceC429680GmJ {
    public final /* synthetic */ InfiniAICreationComponent a;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    public C0GLM(InfiniAICreationComponent infiniAICreationComponent) {
        this.a = infiniAICreationComponent;
    }

    @Override // X.InterfaceC429680GmJ
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Effect effect;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels;
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel;
        Effect effect2;
        List<String> listEmptyList;
        AICreationEditModel aiCreationEditModel;
        String aigcFromGroupId;
        Effect effect3;
        String effect_id;
        PackEditorRuntime editor;
        Function0<C725320SQl> function0;
        C725320SQl c725320SQlInvoke;
        INLEPlayer iNLEPlayerLJIIJ;
        int iNextIndex;
        Map<Integer, AICreationMultipleStylesSlotModel> multipleStylesSlotModels2;
        String effect_id2 = null;
        if (i == 100) {
            if (i2 == 101) {
                if (intent != null) {
                    effect2 = (Effect) intent.getParcelableExtra("ai_creation_create_effect");
                } else {
                    effect2 = null;
                }
                if (!(effect2 instanceof Effect)) {
                    effect2 = null;
                }
                if (intent != null) {
                    listEmptyList = intent.getStringArrayListExtra("ai_creation_create_keywords");
                } else {
                    listEmptyList = null;
                }
                if (effect2 != null) {
                    final InfiniAICreationComponent infiniAICreationComponent = this.a;
                    final Effect effect4 = new Effect(effect2);
                    infiniAICreationComponent.d.setEffect(effect4);
                    infiniAICreationComponent.d.setEffectListString(effect4.getEffect_id());
                    infiniAICreationComponent.d.setTemplateId(effect4.getEffect_id());
                    infiniAICreationComponent.d.setCustomizedKeywords(listEmptyList);
                    infiniAICreationComponent.d.setAigcCreateWay("video_edit_page_tray");
                    AICreationEditModel aiCreationEditModel2 = infiniAICreationComponent.d.getAiCreationEditModel();
                    if (aiCreationEditModel2 != null) {
                        aiCreationEditModel2.setPreloadCount(null);
                    }
                    AICreationEditModel aiCreationEditModel3 = infiniAICreationComponent.d.getAiCreationEditModel();
                    if (aiCreationEditModel3 != null) {
                        aiCreationEditModel3.setMaxCount(null);
                    }
                    String effect_id3 = effect2.getEffect_id();
                    Effect effect5 = infiniAICreationComponent.D;
                    if (effect5 != null) {
                        effect_id2 = effect5.getEffect_id();
                    }
                    infiniAICreationComponent.H1 = Intrinsics.areEqual(effect_id3, effect_id2);
                    infiniAICreationComponent.dq0(null, !infiniAICreationComponent.x, "", "", false, false);
                    int iNextIndex2 = -1;
                    if (infiniAICreationComponent.x) {
                        infiniAICreationComponent.x0();
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        SlipEffect.SlipAIResult slipAIResultC1 = infiniAICreationComponent.c1(SlipAIResultType.EFFECT, (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect4.getIconUrl().getUrlList()), effect4);
                        ArrayList arrayList = (ArrayList) infiniAICreationComponent.K;
                        ListIterator listIterator = arrayList.listIterator(arrayList.size());
                        while (true) {
                            if (listIterator.hasPrevious()) {
                                if (((SlipEffect.SlipAIResult) listIterator.previous()).getType() == SlipAIResultType.EFFECT) {
                                    iNextIndex = listIterator.nextIndex();
                                    break;
                                }
                            } else {
                                iNextIndex = -1;
                                break;
                            }
                        }
                        int i3 = iNextIndex + 1;
                        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel2 = new AICreationMultipleStylesSlotModel(effect4, listEmptyList, infiniAICreationComponent.d1(Integer.valueOf(i3), effect4.getEffectId()), null);
                        AICreationEditModel aiCreationEditModel4 = infiniAICreationComponent.d.getAiCreationEditModel();
                        if (aiCreationEditModel4 != null && (multipleStylesSlotModels2 = aiCreationEditModel4.getMultipleStylesSlotModels()) != null) {
                            multipleStylesSlotModels2.put(Integer.valueOf(i3), aICreationMultipleStylesSlotModel2);
                        }
                        ((ArrayList) infiniAICreationComponent.K).add(i3, slipAIResultC1);
                        infiniAICreationComponent.s1().changeSlipData(infiniAICreationComponent.K);
                        infiniAICreationComponent.H = true;
                        infiniAICreationComponent.lq(i3);
                        infiniAICreationComponent.K1(i3);
                        infiniAICreationComponent.G++;
                        infiniAICreationComponent.z0(i3, AICreationSlotState.LOADING, null, null, null);
                        Intrinsics.checkNotNullParameter(infiniAICreationComponent.getCreationData(), "<this>");
                        CreativeMonitorExperiment.LJ("user_tray_prop_show");
                        infiniAICreationComponent.I50();
                    } else if (C417890GKa.LIZ(infiniAICreationComponent.d.getEffect()) && C418080GKt.LIZ(effect4) && ((aiCreationEditModel = infiniAICreationComponent.d.getAiCreationEditModel()) == null || aiCreationEditModel.getAiCreationQueueInfo() == null)) {
                        infiniAICreationComponent.f13269m = true;
                        AICreationEditModel aiCreationEditModel5 = infiniAICreationComponent.d.getAiCreationEditModel();
                        if (aiCreationEditModel5 != null) {
                            aiCreationEditModel5.setCurRecommendMobModel(C2318591FiY.LIZIZ());
                        }
                        String draftDirFilePath = infiniAICreationComponent.getCreationData().getEditorData().getPackData().get(0).getOriginDataList().get(0).getDraftDirFilePath();
                        if (!C0GUF.LIZJ.LIZ() && (effect3 = infiniAICreationComponent.d.getEffect()) != null && C418080GKt.LIZIZ(effect3)) {
                            InterfaceC418200GLf interfaceC418200GLfG1 = infiniAICreationComponent.g1();
                            if (interfaceC418200GLfG1 != null) {
                                interfaceC418200GLfG1.ub0(draftDirFilePath, QueueState.CountLimit);
                            }
                            return true;
                        }
                        InterfaceC418200GLf interfaceC418200GLfG12 = infiniAICreationComponent.g1();
                        if (interfaceC418200GLfG12 != null) {
                            interfaceC418200GLfG12.ub0(draftDirFilePath, QueueState.Waiting);
                        }
                        AICreationEditModel aiCreationEditModel6 = infiniAICreationComponent.d.getAiCreationEditModel();
                        if (aiCreationEditModel6 != null) {
                            aiCreationEditModel6.setAiCreationQueueInfo(new AICreationQueueInfo(true, 0, "", 60000L, null, 0L, "", null, "", "", 0, null));
                        }
                        AICreationEditModel aiCreationEditModel7 = infiniAICreationComponent.d.getAiCreationEditModel();
                        if (aiCreationEditModel7 != null) {
                            aiCreationEditModel7.setAigcFromGroupId(C1289670jYY.LIZIZ());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("update from_group_id when queue:  ");
                        AICreationEditModel aiCreationEditModel8 = infiniAICreationComponent.d.getAiCreationEditModel();
                        if (aiCreationEditModel8 != null) {
                            aigcFromGroupId = aiCreationEditModel8.getAigcFromGroupId();
                        } else {
                            aigcFromGroupId = null;
                        }
                        sb.append(aigcFromGroupId);
                        StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onActivityResult: currentEffectId = ");
                    Effect effect6 = infiniAICreationComponent.D;
                    if (effect6 != null) {
                        effect_id = effect6.getEffect_id();
                    } else {
                        effect_id = null;
                    }
                    sb2.append(effect_id);
                    sb2.append(", new effect id = ");
                    sb2.append(effect2.getEffect_id());
                    sb2.append(", needRefresh = ");
                    sb2.append(infiniAICreationComponent.H1);
                    StringBuilderCache.release(sb2);
                    if (infiniAICreationComponent.x) {
                        ArrayList arrayList2 = (ArrayList) infiniAICreationComponent.K;
                        ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
                        while (true) {
                            if (!listIterator2.hasPrevious()) {
                                break;
                            }
                            if (((SlipEffect.SlipAIResult) listIterator2.previous()).getType() == SlipAIResultType.EFFECT) {
                                iNextIndex2 = listIterator2.nextIndex();
                                break;
                            }
                        }
                        if (infiniAICreationComponent.H1) {
                            infiniAICreationComponent.Z0(effect4, new ALambdaS103S0201000_9(infiniAICreationComponent, effect4, iNextIndex2, 7));
                        } else {
                            infiniAICreationComponent.Z0(effect4, new ALambdaS103S0201000_9(infiniAICreationComponent, effect4, iNextIndex2, 8));
                        }
                    } else if (infiniAICreationComponent.H1) {
                        InterfaceC741680SwN interfaceC741680SwNH1 = infiniAICreationComponent.h1();
                        if (interfaceC741680SwNH1 != null && (editor = interfaceC741680SwNH1.getEditor()) != null && (function0 = editor.LJIJJ) != null && (c725320SQlInvoke = function0.invoke()) != null && (iNLEPlayerLJIIJ = c725320SQlInvoke.LJIIJ()) != null) {
                            iNLEPlayerLJIIJ.R0(0L, NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, new INLEListenerSeek() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationComponent$onAddEffectSelected$1$onActivityResult$fetchAndApplyEffect$3
                                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                                public final void LIZ(int i4) {
                                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("seekTimeDone ret=");
                                    sb3.append(i4);
                                    C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb3));
                                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(infiniAICreationComponent, effect4, 70));
                                }
                            });
                        }
                    } else {
                        infiniAICreationComponent.P0(effect4, false);
                    }
                }
                InfiniAICreationComponent infiniAICreationComponent2 = this.a;
                if (!infiniAICreationComponent2.x) {
                    infiniAICreationComponent2.W.clear();
                }
                return true;
            }
        } else {
            if (i == 100) {
            }
            return false;
        }
        if (i2 == 102) {
            InfiniAICreationComponent infiniAICreationComponent3 = this.a;
            if (infiniAICreationComponent3.x) {
                C0GU1 effectPlatform = infiniAICreationComponent3.getEffectPlatform();
                AICreationEditModel aiCreationEditModel9 = this.a.d.getAiCreationEditModel();
                if (aiCreationEditModel9 != null && (multipleStylesSlotModels = aiCreationEditModel9.getMultipleStylesSlotModels()) != null && (aICreationMultipleStylesSlotModel = multipleStylesSlotModels.get(Integer.valueOf(this.a.F))) != null) {
                    effect = aICreationMultipleStylesSlotModel.getEffect();
                } else {
                    effect = null;
                }
                infiniAICreationComponent3.I = effectPlatform.LJIJI(effect);
            }
            InfiniAICreationComponent infiniAICreationComponent4 = this.a;
            infiniAICreationComponent4.H = true;
            infiniAICreationComponent4.lq(infiniAICreationComponent4.F);
            InfiniAICreationComponent infiniAICreationComponent5 = this.a;
            if (!infiniAICreationComponent5.x) {
                infiniAICreationComponent5.W.clear();
            }
            return true;
        }
        return false;
    }
}
