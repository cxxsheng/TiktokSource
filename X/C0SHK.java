package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHK {
    public static String[] LIZIZ(C0SHZ editorContext) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        List<String> listLJIIJJI = editorContext.getPlayer().LJIIJJI();
        if (listLJIIJJI == null || (strArr = (String[]) listLJIIJJI.toArray(new String[0])) == null) {
            return new String[0];
        }
        return strArr;
    }

    public static boolean LIZJ(C0SHZ editorContext) {
        NLETrackSlot selectedTrackSlot;
        char c;
        long fadeInLength;
        long fadeOutLength;
        NLEVideoAnimation next;
        NLEVideoAnimation next2;
        NLEVideoAnimation next3;
        C0SMR c0smr;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        NLESegmentAudio nLESegmentAudioDynamicCast2;
        NLESegmentAudio nLESegmentAudioDynamicCast3;
        NLESegmentAudio nLESegmentAudioDynamicCast4;
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        NLETrack selectedTrack = editorContext.getSelectedTrack();
        if (selectedTrack != null && (selectedTrackSlot = editorContext.getSelectedTrackSlot()) != null) {
            editorContext.getPlayer().pause();
            long jLJ = editorContext.getPlayer().LJ();
            if (selectedTrackSlot.LIZLLL() - C721520SBv.LJJ(jLJ) > 100000 && C721520SBv.LJJ(jLJ) - selectedTrackSlot.LJIIJJI() > 100000) {
                NLEModel nleModel = C722920SHf.LJIIJ(editorContext);
                long j = 1 + jLJ;
                long jLJJ = C721520SBv.LJJ(j);
                Intrinsics.checkNotNullParameter(nleModel, "nleModel");
                if (C0SB1.LIZIZ) {
                    int iLIZ = C0SB1.LIZ(nleModel, selectedTrackSlot);
                    NLETrack nLETrackLIZ = C721260SAv.LIZ(nleModel);
                    if (nLETrackLIZ != null && (nLETrackSlotLJJLIIIJL = nLETrackLIZ.LJJLIIIJL(iLIZ)) != null) {
                        NLETrackType nLETrackTypeLJJLJ = nLETrackLIZ.LJJLJ();
                        Intrinsics.checkNotNullExpressionValue(nLETrackTypeLJJLJ, "getTrackType(...)");
                        int iLIZ2 = C712170Rps.LIZ(nleModel, nLETrackTypeLJJLJ);
                        Pair<NLETrackSlot, NLETrackSlot> pairLJLJI = nLETrackLIZ.LJLJI(jLJJ, nLETrackSlotLJJLIIIJL);
                        NLETrackSlot first = pairLJLJI.getFirst();
                        if (first != null) {
                            first.LJJZZIII(null);
                        }
                        NLETrackSlot second = pairLJLJI.getSecond();
                        if (second != null) {
                            second.LJJIIJ(iLIZ2);
                        }
                    }
                }
                int iLIZ3 = C712170Rps.LIZ(C722920SHf.LJIIJ(editorContext), C722920SHf.LJIILJJIL(selectedTrack));
                String uuid = selectedTrackSlot.getUUID();
                if (C722920SHf.LJIILJJIL(selectedTrack) == NLETrackType.AUDIO) {
                    if (selectedTrackSlot.hasExtra("audio_stick_points")) {
                        selectedTrack.setExtra("track_extra_is_user_edit_video", "true");
                    }
                    if (!Intrinsics.areEqual(selectedTrack.getExtra("AudioTrackType"), "BGM") && !Intrinsics.areEqual(selectedTrack.getExtra("AudioTrackType"), "EDITOR_MUSIC")) {
                        if (!selectedTrack.hasExtra("track_extra_is_audio_divided")) {
                            selectedTrack.setExtra("track_extra_is_audio_divided", "true");
                        }
                    } else {
                        long jLIZLLL = selectedTrackSlot.LIZLLL() - selectedTrackSlot.LJ();
                        selectedTrack.setExtra("AudioTrackType", "EDITOR_MUSIC");
                        selectedTrackSlot.LJJIII(selectedTrackSlot.LJIIJJI() + jLIZLLL);
                        NLESegmentAudio nLESegmentAudioDynamicCast5 = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot.LJJLIIIJILLIZJL());
                        nLESegmentAudioDynamicCast5.setTimeClipEnd((long) (nLESegmentAudioDynamicCast5.getTimeClipStart() + (jLIZLLL * nLESegmentAudioDynamicCast5.getSpeed())));
                    }
                } else if (C722920SHf.LJIILJJIL(selectedTrack) == NLETrackType.VIDEO && !selectedTrack.hasExtra("track_extra_is_video_divided")) {
                    selectedTrack.setExtra("track_extra_is_video_divided", "true");
                }
                NLESegmentAudio nLESegmentAudioDynamicCast6 = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast6 == null || (nLESegmentAudioDynamicCast6.getFadeInLength() == 0 && nLESegmentAudioDynamicCast6.getFadeOutLength() == 0)) {
                    c = 0;
                } else if (nLESegmentAudioDynamicCast6.getFadeInLength() > 0 && nLESegmentAudioDynamicCast6.getFadeOutLength() == 0) {
                    c = 1;
                } else if (nLESegmentAudioDynamicCast6.getFadeInLength() == 0 && nLESegmentAudioDynamicCast6.getFadeOutLength() > 0) {
                    c = 2;
                } else {
                    c = 3;
                }
                NLESegmentAudio nLESegmentAudioDynamicCast7 = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast7 != null) {
                    fadeInLength = nLESegmentAudioDynamicCast7.getFadeInLength();
                } else {
                    fadeInLength = 0;
                }
                NLESegmentAudio nLESegmentAudioDynamicCast8 = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot.LJJLIIIJILLIZJL());
                if (nLESegmentAudioDynamicCast8 != null) {
                    fadeOutLength = nLESegmentAudioDynamicCast8.getFadeOutLength();
                } else {
                    fadeOutLength = 0;
                }
                Pair<NLETrackSlot, NLETrackSlot> pairLJLJI2 = selectedTrack.LJLJI(C721520SBv.LJJ(j), selectedTrackSlot);
                pairLJLJI2.getSecond();
                pairLJLJI2.getFirst().LJJZZIII(null);
                ArrayList<NLEVideoAnimation> arrayListLJJLIL = pairLJLJI2.getFirst().LJJLIL();
                if (arrayListLJJLIL != null) {
                    Iterator<NLEVideoAnimation> it = arrayListLJJLIL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual("anim_in", next.getExtra("anim_type"))) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                } else {
                    next = null;
                }
                ArrayList<NLEVideoAnimation> arrayListLJJLIL2 = pairLJLJI2.getFirst().LJJLIL();
                if (arrayListLJJLIL2 != null) {
                    Iterator<NLEVideoAnimation> it2 = arrayListLJJLIL2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (Intrinsics.areEqual("anim_out", next2.getExtra("anim_type"))) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                } else {
                    next2 = null;
                }
                ArrayList<NLEVideoAnimation> arrayListLJJLIL3 = pairLJLJI2.getFirst().LJJLIL();
                if (arrayListLJJLIL3 != null) {
                    Iterator<NLEVideoAnimation> it3 = arrayListLJJLIL3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next3 = it3.next();
                            if (Intrinsics.areEqual("anim_all", next3.getExtra("anim_type"))) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                } else {
                    next3 = null;
                }
                if (next2 != null) {
                    pairLJLJI2.getFirst().LJJJJJL();
                }
                if (next != null) {
                    pairLJLJI2.getSecond().LJJJJJL();
                }
                if (next3 != null) {
                    pairLJLJI2.getSecond().LJJJJJL();
                }
                pairLJLJI2.getSecond().LJJIIJ(iLIZ3);
                if (C722920SHf.LJIILJJIL(selectedTrack) == NLETrackType.VIDEO && selectedTrack.LJJLIIIJ() && !pairLJLJI2.getFirst().hasExtra("split_ref_name")) {
                    pairLJLJI2.getFirst().setExtra("split_ref_name", uuid);
                    pairLJLJI2.getSecond().setExtra("split_ref_name", uuid);
                }
                if (C722920SHf.LJIILJJIL(selectedTrack) == NLETrackType.AUDIO) {
                    NLETrackSlot first2 = pairLJLJI2.getFirst();
                    NLETrackSlot second2 = pairLJLJI2.getSecond();
                    if (c != 1) {
                        if (c != 2) {
                            if (c == 3) {
                                NLESegmentAudio nLESegmentAudioDynamicCast9 = NLESegmentAudio.dynamicCast((NLENode) first2.LJJLIIIJILLIZJL());
                                if (nLESegmentAudioDynamicCast9 != null) {
                                    nLESegmentAudioDynamicCast9.setFadeOutLength(0L);
                                }
                                NLESegmentAudio nLESegmentAudioDynamicCast10 = NLESegmentAudio.dynamicCast((NLENode) second2.LJJLIIIJILLIZJL());
                                if (nLESegmentAudioDynamicCast10 != null) {
                                    nLESegmentAudioDynamicCast10.setFadeInLength(0L);
                                }
                                long j2 = 2;
                                if (fadeInLength > first2.getDuration() / j2 && (nLESegmentAudioDynamicCast4 = NLESegmentAudio.dynamicCast((NLENode) first2.LJJLIIIJILLIZJL())) != null) {
                                    nLESegmentAudioDynamicCast4.setFadeInLength(first2.getDuration() / j2);
                                }
                                if (fadeOutLength > second2.getDuration() / j2 && (nLESegmentAudioDynamicCast3 = NLESegmentAudio.dynamicCast((NLENode) second2.LJJLIIIJILLIZJL())) != null) {
                                    nLESegmentAudioDynamicCast3.setFadeOutLength(second2.getDuration() / j2);
                                }
                            }
                        } else {
                            NLESegmentAudio nLESegmentAudioDynamicCast11 = NLESegmentAudio.dynamicCast((NLENode) first2.LJJLIIIJILLIZJL());
                            if (nLESegmentAudioDynamicCast11 != null) {
                                nLESegmentAudioDynamicCast11.setFadeOutLength(0L);
                            }
                            long j3 = 2;
                            if (fadeOutLength > second2.getDuration() / j3 && (nLESegmentAudioDynamicCast2 = NLESegmentAudio.dynamicCast((NLENode) second2.LJJLIIIJILLIZJL())) != null) {
                                nLESegmentAudioDynamicCast2.setFadeOutLength(second2.getDuration() / j3);
                            }
                        }
                    } else {
                        NLESegmentAudio nLESegmentAudioDynamicCast12 = NLESegmentAudio.dynamicCast((NLENode) second2.LJJLIIIJILLIZJL());
                        if (nLESegmentAudioDynamicCast12 != null) {
                            nLESegmentAudioDynamicCast12.setFadeInLength(0L);
                        }
                        long j4 = 2;
                        if (fadeInLength > pairLJLJI2.getFirst().getDuration() / j4 && (nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) first2.LJJLIIIJILLIZJL())) != null) {
                            nLESegmentAudioDynamicCast.setFadeInLength(first2.getDuration() / j4);
                        }
                    }
                }
                NLETrackSlot first3 = pairLJLJI2.getFirst();
                Intrinsics.checkNotNullExpressionValue(first3, "<get-first>(...)");
                if (C721520SBv.LJIIZILJ(first3)) {
                    c0smr = new C0SMR(ActionType.EDIT_SOUND_EFFECT.getNameId());
                } else {
                    c0smr = new C0SMR(ActionType.SPLIT.getNameId());
                }
                C722920SHf.LJI(editorContext, GsonUtil.LIZIZ(c0smr));
                editorContext.getPlayer().seek(jLJ);
                C722920SHf.LJIJI(editorContext, "move_track_to_position", Long.valueOf(C721520SBv.LJJ(jLJ)));
                C722920SHf.LJIJI(editorContext, "select_slot_event", new C0SNK(selectedTrackSlot, 0, null, 10));
                return true;
            }
            C0SU7.LIZJ("当前位置不可分割");
            return false;
        }
        return false;
    }

    public static long LIZ(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        if (nLETrackSlot != null && nLETrackSlot2 != null) {
            if (nLETrackSlot.getDuration() > nLETrackSlot2.getDuration()) {
                return nLETrackSlot2.getDuration() / 2;
            }
            return nLETrackSlot.getDuration() / 2;
        }
        return 0L;
    }
}
