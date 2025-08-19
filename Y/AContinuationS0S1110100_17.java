package Y;

import X.C0SPH;
import X.C692300Qyv;
import X.C738590SrO;
import X.C759160TjT;
import X.InterfaceC738570SrM;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.QueryAudioResponse;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleWorkerComponent$requestSubtitleByTaskId$2$1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AContinuationS0S1110100_17 implements Continuation {
    public final int $t;
    public long j3;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS0S1110100_17 aContinuationS0S1110100_17, Task task) {
        String language;
        String strValueOf;
        String language2;
        Integer numValueOf;
        QueryAudioResponse videoCaption;
        ArrayList<UtteranceWithWords> utterances;
        String str;
        String language3 = null;
        if (!task.isFaulted() && !task.isCancelled()) {
            if (task.isCompleted()) {
                ((ArrayList) SubtitleMobExtKt.LJFF).add(Long.valueOf(System.currentTimeMillis() - aContinuationS0S1110100_17.j3));
                if (((SubmitAudioBody) task.getResult()).getStatusCode() == 0) {
                    ArrayList<UtteranceWithWords> utterances2 = ((SubmitAudioBody) task.getResult()).getVideoCaption().getUtterances();
                    InterfaceC738570SrM interfaceC738570SrM = ((SubtitleWorker) aContinuationS0S1110100_17.l1).l;
                    if (interfaceC738570SrM != null) {
                        interfaceC738570SrM.LJFF(Intrinsics.areEqual(((SubmitAudioBody) task.getResult()).getMandarinTranslationDisabled(), Boolean.FALSE));
                    }
                    InterfaceC738570SrM interfaceC738570SrM2 = ((SubtitleWorker) aContinuationS0S1110100_17.l1).l;
                    if (interfaceC738570SrM2 != null) {
                        interfaceC738570SrM2.LJII(((SubmitAudioBody) task.getResult()).getLanguage());
                    }
                    SubtitleExtentionsKt.LIZ();
                    if (utterances2.isEmpty()) {
                        InterfaceC738570SrM interfaceC738570SrM3 = ((SubtitleWorker) aContinuationS0S1110100_17.l1).l;
                        if (interfaceC738570SrM3 != null) {
                            interfaceC738570SrM3.LIZIZ();
                        }
                        str = "empty";
                    } else {
                        QmiHandler.removeCallbacksAndMessages2(((SubtitleWorker) aContinuationS0S1110100_17.l1).k, null);
                        SubtitleWorker subtitleWorker = (SubtitleWorker) aContinuationS0S1110100_17.l1;
                        subtitleWorker.f12555m = utterances2;
                        if (aContinuationS0S1110100_17.z2) {
                            InterfaceC738570SrM interfaceC738570SrM4 = subtitleWorker.l;
                            if (interfaceC738570SrM4 != null) {
                                interfaceC738570SrM4.LJIIIIZZ(utterances2);
                            }
                        } else {
                            InterfaceC738570SrM interfaceC738570SrM5 = subtitleWorker.l;
                            if (interfaceC738570SrM5 != null) {
                                interfaceC738570SrM5.LIZJ(utterances2);
                            }
                        }
                        str = "succeed";
                    }
                    SubmitAudioBody submitAudioBody = (SubmitAudioBody) task.getResult();
                    if (submitAudioBody != null) {
                        language3 = submitAudioBody.getLanguage();
                    }
                    SubtitleMobExtKt.LIZIZ(language3, str, "", ((SubtitleWorker) aContinuationS0S1110100_17.l1).LJ(), ((SubtitleWorker) aContinuationS0S1110100_17.l1).c, "");
                } else {
                    if (((SubmitAudioBody) task.getResult()).getStatusCode() == 2172) {
                        InterfaceC738570SrM interfaceC738570SrM6 = ((SubtitleWorker) aContinuationS0S1110100_17.l1).l;
                        if (interfaceC738570SrM6 != null) {
                            interfaceC738570SrM6.LIZIZ();
                        }
                    } else if (((SubmitAudioBody) task.getResult()).getStatusCode() == 2171) {
                        ((SubtitleWorker) aContinuationS0S1110100_17.l1).LJIIIIZZ(aContinuationS0S1110100_17.s0, aContinuationS0S1110100_17.z2);
                    } else {
                        SubtitleWorker subtitleWorker2 = (SubtitleWorker) aContinuationS0S1110100_17.l1;
                        InterfaceC738570SrM interfaceC738570SrM7 = subtitleWorker2.l;
                        if (interfaceC738570SrM7 != null) {
                            interfaceC738570SrM7.LIZLLL(new ALambdaS901S0100000_17(subtitleWorker2, 188));
                        }
                    }
                    SubmitAudioBody submitAudioBody2 = (SubmitAudioBody) task.getResult();
                    if (submitAudioBody2 != null) {
                        language2 = submitAudioBody2.getLanguage();
                    } else {
                        language2 = null;
                    }
                    SubtitleMobExtKt.LIZIZ(language2, "error", String.valueOf(((SubmitAudioBody) task.getResult()).getStatusCode()), ((SubtitleWorker) aContinuationS0S1110100_17.l1).LJ(), ((SubtitleWorker) aContinuationS0S1110100_17.l1).c, "query");
                    boolean z = aContinuationS0S1110100_17.z2;
                    VideoPublishEditModel videoPublishEditModelLJ = ((SubtitleWorker) aContinuationS0S1110100_17.l1).LJ();
                    SubmitAudioBody submitAudioBody3 = (SubmitAudioBody) task.getResult();
                    if (submitAudioBody3 != null && (videoCaption = submitAudioBody3.getVideoCaption()) != null && (utterances = videoCaption.getUtterances()) != null) {
                        Iterator<UtteranceWithWords> it = utterances.iterator();
                        int length = 0;
                        while (it.hasNext()) {
                            length += it.next().getText().length();
                        }
                        numValueOf = Integer.valueOf(length);
                    } else {
                        numValueOf = null;
                    }
                    SubtitleMobExtKt.LIZLLL(videoPublishEditModelLJ, false, numValueOf, z, null);
                }
            }
        } else {
            ((ArrayList) SubtitleMobExtKt.LJFF).add(Long.valueOf(System.currentTimeMillis() - aContinuationS0S1110100_17.j3));
            ((SubtitleWorker) aContinuationS0S1110100_17.l1).LJIIIIZZ(aContinuationS0S1110100_17.s0, aContinuationS0S1110100_17.z2);
            SubmitAudioBody submitAudioBody4 = (SubmitAudioBody) task.getResult();
            if (submitAudioBody4 != null) {
                language = submitAudioBody4.getLanguage();
            } else {
                language = null;
            }
            if (task.getError() != null) {
                strValueOf = task.getError().getMessage();
            } else if (task.getResult() != null) {
                strValueOf = String.valueOf(((SubmitAudioBody) task.getResult()).getStatusCode());
            } else {
                strValueOf = "";
            }
            SubtitleMobExtKt.LIZIZ(language, "error", strValueOf, ((SubtitleWorker) aContinuationS0S1110100_17.l1).LJ(), ((SubtitleWorker) aContinuationS0S1110100_17.l1).c, "task_not_completed");
            SubtitleMobExtKt.LIZLLL(((SubtitleWorker) aContinuationS0S1110100_17.l1).LJ(), false, null, aContinuationS0S1110100_17.z2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$1(AContinuationS0S1110100_17 aContinuationS0S1110100_17, Task task) {
        String language;
        String strValueOf;
        Boolean bool;
        C692300Qyv c692300QyvY6;
        Integer numValueOf;
        String statusMsg;
        String language2;
        Boolean bool2;
        Integer numValueOf2;
        QueryAudioResponse videoCaption;
        ArrayList<UtteranceWithWords> utterances;
        C692300Qyv c692300QyvY62;
        ArrayList<UtteranceWithWords> utterances2;
        String str;
        String language3;
        Boolean bool3;
        C692300Qyv c692300QyvY63;
        String language4;
        boolean zAreEqual;
        QueryAudioResponse videoCaption2;
        if (!((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).f13525m) {
            C738590SrO.LIZJ.LJIIJ("request subtitle - query submit timeout");
        } else {
            String str2 = "clip_edit_page";
            if (!task.isFaulted() && !task.isCancelled()) {
                if (task.isCompleted()) {
                    ((ArrayList) SubtitleMobExtKt.LJFF).add(Long.valueOf(System.currentTimeMillis() - aContinuationS0S1110100_17.j3));
                    SubmitAudioBody submitAudioBody = (SubmitAudioBody) task.getResult();
                    if (submitAudioBody != null && submitAudioBody.getStatusCode() == 0) {
                        SubmitAudioBody submitAudioBody2 = (SubmitAudioBody) task.getResult();
                        if (submitAudioBody2 != null && (videoCaption2 = submitAudioBody2.getVideoCaption()) != null) {
                            utterances2 = videoCaption2.getUtterances();
                        } else {
                            utterances2 = null;
                        }
                        InterfaceC738570SrM interfaceC738570SrM = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).l;
                        if (interfaceC738570SrM != null) {
                            SubmitAudioBody submitAudioBody3 = (SubmitAudioBody) task.getResult();
                            if (submitAudioBody3 != null) {
                                zAreEqual = Intrinsics.areEqual(submitAudioBody3.getMandarinTranslationDisabled(), Boolean.FALSE);
                            } else {
                                zAreEqual = false;
                            }
                            interfaceC738570SrM.LJFF(zAreEqual);
                        }
                        InterfaceC738570SrM interfaceC738570SrM2 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).l;
                        if (interfaceC738570SrM2 != null) {
                            SubmitAudioBody submitAudioBody4 = (SubmitAudioBody) task.getResult();
                            if (submitAudioBody4 != null) {
                                language4 = submitAudioBody4.getLanguage();
                            } else {
                                language4 = null;
                            }
                            interfaceC738570SrM2.LJII(language4);
                        }
                        SubtitleExtentionsKt.LIZ();
                        if (utterances2 != null && !utterances2.isEmpty()) {
                            QmiHandler.removeCallbacksAndMessages2(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).i, null);
                            if (utterances2 != null) {
                                ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).k = utterances2;
                            }
                            if (aContinuationS0S1110100_17.z2) {
                                InterfaceC738570SrM interfaceC738570SrM3 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).l;
                                if (interfaceC738570SrM3 != null) {
                                    interfaceC738570SrM3.LJIIIIZZ(utterances2);
                                }
                            } else {
                                InterfaceC738570SrM interfaceC738570SrM4 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).l;
                                if (interfaceC738570SrM4 != null) {
                                    interfaceC738570SrM4.LIZJ(utterances2);
                                }
                            }
                            str = "succeed";
                        } else {
                            InterfaceC738570SrM interfaceC738570SrM5 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).l;
                            if (interfaceC738570SrM5 != null) {
                                interfaceC738570SrM5.LIZIZ();
                            }
                            str = "empty";
                        }
                        C738590SrO c738590SrO = C738590SrO.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request subtitle - query submit succeed | ");
                        sb.append(str);
                        c738590SrO.LJIIJ(StringBuilderCache.release(sb));
                        SubmitAudioBody submitAudioBody5 = (SubmitAudioBody) task.getResult();
                        if (submitAudioBody5 != null) {
                            language3 = submitAudioBody5.getLanguage();
                        } else {
                            language3 = null;
                        }
                        CreationData creationData = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).getCreationData();
                        int iD0 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).D0();
                        Integer numValueOf3 = Integer.valueOf(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).t0().u0(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).t0().A0()));
                        C0SPH c0sphS0 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).s0();
                        if (c0sphS0 != null && (c692300QyvY63 = c0sphS0.Y6()) != null) {
                            bool3 = (Boolean) c692300QyvY63.getValue();
                        } else {
                            bool3 = null;
                        }
                        if (!C759160TjT.LIZLLL(bool3)) {
                            str2 = null;
                        }
                        InfiniSubtitleMobKt.LIZLLL(language3, str, "", creationData, iD0, "", numValueOf3, str2);
                    } else {
                        C738590SrO c738590SrO2 = C738590SrO.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("request subtitle - query submit failed | ");
                        SubmitAudioBody submitAudioBody6 = (SubmitAudioBody) task.getResult();
                        if (submitAudioBody6 != null) {
                            numValueOf = Integer.valueOf(submitAudioBody6.getStatusCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(" | ");
                        SubmitAudioBody submitAudioBody7 = (SubmitAudioBody) task.getResult();
                        if (submitAudioBody7 != null) {
                            statusMsg = submitAudioBody7.getStatusMsg();
                        } else {
                            statusMsg = null;
                        }
                        sb2.append(statusMsg);
                        c738590SrO2.LJ(StringBuilderCache.release(sb2));
                        SubmitAudioBody submitAudioBody8 = (SubmitAudioBody) task.getResult();
                        if (submitAudioBody8 != null && submitAudioBody8.getStatusCode() == 2172) {
                            InterfaceC738570SrM interfaceC738570SrM6 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).l;
                            if (interfaceC738570SrM6 != null) {
                                interfaceC738570SrM6.LIZIZ();
                            }
                        } else {
                            SubmitAudioBody submitAudioBody9 = (SubmitAudioBody) task.getResult();
                            if (submitAudioBody9 != null && submitAudioBody9.getStatusCode() == 2171) {
                                ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).B0(aContinuationS0S1110100_17.s0, aContinuationS0S1110100_17.z2);
                            } else if (task.getResult() == null) {
                                ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).A0(aContinuationS0S1110100_17.s0, aContinuationS0S1110100_17.z2);
                            } else {
                                InterfaceC738570SrM interfaceC738570SrM7 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).l;
                                if (interfaceC738570SrM7 != null) {
                                    interfaceC738570SrM7.LIZLLL(new InfiniSubtitleWorkerComponent$requestSubtitleByTaskId$2$1((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1));
                                }
                            }
                        }
                        SubmitAudioBody submitAudioBody10 = (SubmitAudioBody) task.getResult();
                        if (submitAudioBody10 != null) {
                            language2 = submitAudioBody10.getLanguage();
                        } else {
                            language2 = null;
                        }
                        String strValueOf2 = String.valueOf(((SubmitAudioBody) task.getResult()).getStatusCode());
                        CreationData creationData2 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).getCreationData();
                        int iD02 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).D0();
                        Integer numValueOf4 = Integer.valueOf(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).t0().u0(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).t0().A0()));
                        C0SPH c0sphS02 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).s0();
                        if (c0sphS02 != null && (c692300QyvY62 = c0sphS02.Y6()) != null) {
                            bool2 = (Boolean) c692300QyvY62.getValue();
                        } else {
                            bool2 = null;
                        }
                        if (!C759160TjT.LIZLLL(bool2)) {
                            str2 = null;
                        }
                        InfiniSubtitleMobKt.LIZLLL(language2, "error", strValueOf2, creationData2, iD02, "query", numValueOf4, str2);
                        CreationData creationData3 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).getCreationData();
                        boolean z = aContinuationS0S1110100_17.z2;
                        SubmitAudioBody submitAudioBody11 = (SubmitAudioBody) task.getResult();
                        if (submitAudioBody11 != null && (videoCaption = submitAudioBody11.getVideoCaption()) != null && (utterances = videoCaption.getUtterances()) != null) {
                            Iterator<UtteranceWithWords> it = utterances.iterator();
                            int length = 0;
                            while (it.hasNext()) {
                                length += it.next().getText().length();
                            }
                            numValueOf2 = Integer.valueOf(length);
                        } else {
                            numValueOf2 = null;
                        }
                        InfiniSubtitleMobKt.LJJIJIIJIL(creationData3, false, numValueOf2, z, null);
                    }
                }
            } else {
                C738590SrO c738590SrO3 = C738590SrO.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request subtitle - query submit cancel | ");
                sb3.append(task.getError().getMessage());
                c738590SrO3.LJIIJ(StringBuilderCache.release(sb3));
                ((ArrayList) SubtitleMobExtKt.LJFF).add(Long.valueOf(System.currentTimeMillis() - aContinuationS0S1110100_17.j3));
                ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).B0(aContinuationS0S1110100_17.s0, aContinuationS0S1110100_17.z2);
                SubmitAudioBody submitAudioBody12 = (SubmitAudioBody) task.getResult();
                if (submitAudioBody12 != null) {
                    language = submitAudioBody12.getLanguage();
                } else {
                    language = null;
                }
                if (task.getError() != null) {
                    strValueOf = task.getError().getMessage();
                } else if (task.getResult() != null) {
                    strValueOf = String.valueOf(((SubmitAudioBody) task.getResult()).getStatusCode());
                } else {
                    strValueOf = "";
                }
                CreationData creationData4 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).getCreationData();
                int iD03 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).D0();
                Integer numValueOf5 = Integer.valueOf(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).t0().u0(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).t0().A0()));
                C0SPH c0sphS03 = ((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).s0();
                if (c0sphS03 != null && (c692300QyvY6 = c0sphS03.Y6()) != null) {
                    bool = (Boolean) c692300QyvY6.getValue();
                } else {
                    bool = null;
                }
                if (!C759160TjT.LIZLLL(bool)) {
                    str2 = null;
                }
                InfiniSubtitleMobKt.LIZLLL(language, "error", strValueOf, creationData4, iD03, "task_not_completed", numValueOf5, str2);
                InfiniSubtitleMobKt.LJJIJIIJIL(((InfiniSubtitleWorkerComponent) aContinuationS0S1110100_17.l1).getCreationData(), false, null, aContinuationS0S1110100_17.z2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS0S1110100_17(long j, Object obj, String str, boolean z, int i) {
        this.$t = i;
        this.j3 = j;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
    }
}
