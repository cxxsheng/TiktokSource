package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.davinci.bottom.panel.AudioDesalinationFragment;
import com.ss.android.ugc.aweme.davinci.bottom.panel.SpeedNormalFragment;
import com.ss.android.ugc.aweme.davinci.bottom.panel.VolumeFragment;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import com.ss.ugc.android.editor.bottom.viewmodel.AudioViewModel;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721170SAm extends C0SIV {
    public final InterfaceC721180SAn LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final List<String> LJI;
    public final Lazy LJII;

    public final NLEEditorContext LIZLLL() {
        return (NLEEditorContext) this.LJ.getValue();
    }

    public final InterfaceC744940T3x LJ() {
        return (InterfaceC744940T3x) this.LJFF.getValue();
    }

    @Override // X.C0SIY
    public final boolean LIZ(C724500SNh funcItem) {
        Intrinsics.checkNotNullParameter(funcItem, "funcItem");
        return this.LJI.contains(funcItem.LIZLLL);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C0SIY
    public final void LIZIZ(C724500SNh funcItem) {
        InterfaceC721180SAn interfaceC721180SAn;
        String extra;
        InterfaceC721180SAn interfaceC721180SAn2;
        InterfaceC721180SAn interfaceC721180SAn3;
        InterfaceC744940T3x interfaceC744940T3xLJ;
        String extra2;
        String nameId;
        NLESegmentAudio nLESegmentAudioDynamicCast;
        Intrinsics.checkNotNullParameter(funcItem, "funcItem");
        if (!funcItem.LJFF) {
            String string = this.LIZ.getString(R.string.__res_0x7f110378);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C0SU7.LIZJ(string);
        }
        String str = funcItem.LIZLLL;
        switch (str.hashCode()) {
            case -1877997004:
                if (str.equals("audio_delete")) {
                    InterfaceC744940T3x interfaceC744940T3xLJ2 = LJ();
                    if (interfaceC744940T3xLJ2 != null) {
                        AdvancedEditMobHelperKt.LJIL(interfaceC744940T3xLJ2, C711600Rox.LIZ(LIZLLL()));
                    }
                    NLETrackSlot selectedTrackSlot = LIZLLL().getSelectedTrackSlot();
                    if (selectedTrackSlot != null && C721520SBv.LJIIZILJ(selectedTrackSlot)) {
                        nameId = ActionType.DELETE_SOUND_EFFECT.getNameId();
                    } else if (ADVEditorSupportSoundEffect.LIZ()) {
                        nameId = ActionType.DELETE_MUSIC.getNameId();
                    } else {
                        nameId = ActionType.DELETE_AUDIO.getNameId();
                    }
                    NLETrack selectedTrack = LIZLLL().getSelectedTrack();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean zDeleteAudio = ((AudioViewModel) this.LJII.getValue()).deleteAudio();
                    if (EnableEditKitAudio.LIZ()) {
                        List<NLETrack> listLIZ = C710490RnA.LIZ(C722920SHf.LJIIJ(LIZLLL()));
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((ArrayList) listLIZ).iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            NLETrack nLETrack = (NLETrack) next;
                            if (!C721520SBv.LJIIL(nLETrack)) {
                                if (C721520SBv.LJIILIIL(nLETrack)) {
                                    Intrinsics.checkNotNullParameter(nLETrack, "<this>");
                                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                                    if (!(arrayListLJJLIIIJLLLLLLLZ instanceof Collection) || !arrayListLJJLIIIJLLLLLLLZ.isEmpty()) {
                                        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                                        while (it2.hasNext()) {
                                            NLETrackSlot next2 = it2.next();
                                            Intrinsics.checkNotNull(next2);
                                            if (C721520SBv.LJIIZILJ(next2)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            arrayList.add(next);
                        }
                        if (!arrayList.isEmpty() && arrayList.size() <= 1) {
                            NLETrack nLETrack2 = (NLETrack) arrayList.get(0);
                            if (!C721520SBv.LJIIL(nLETrack2) && nLETrack2.LJJLIIIJLLLLLLLZ().size() <= 1) {
                                NLETrackSlot nLETrackSlot = nLETrack2.LJJLIIIJLLLLLLLZ().get(0);
                                if (nLETrackSlot.getSpeed() == 1.0f && ((nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL())) == null || (nLESegmentAudioDynamicCast.getFadeInLength() <= 0 && nLESegmentAudioDynamicCast.getFadeOutLength() <= 0))) {
                                    long jLJ = LIZLLL().getMainTrack().LJ();
                                    long jLIZLLL = LIZLLL().getMainTrack().LIZLLL();
                                    long j = 1000000;
                                    long duration = nLETrackSlot.LJJLIIIJILLIZJL().getResource().getDuration() / j;
                                    long jLIZIZ = nLETrackSlot.LIZIZ() / j;
                                    if (nLETrackSlot.LJ() <= jLJ && (nLETrackSlot.LIZIZ() == -2 || nLETrackSlot.LIZIZ() == jLIZLLL || jLIZIZ == duration)) {
                                        C712030Rpe.LJIL(nLETrack2, "BGM");
                                    }
                                }
                            }
                        }
                    }
                    C722920SHf.LJI(LIZLLL(), nameId);
                    AdvancedEditMobHelperKt.LJJ(System.currentTimeMillis() - jCurrentTimeMillis);
                    if (zDeleteAudio) {
                        if (!C722920SHf.LJIIJ(LIZLLL()).LJJLIIIJL().contains(selectedTrack)) {
                            selectedTrack = null;
                        }
                        C722920SHf.LJIJI(LIZLLL(), "delete_slot_event", new C721190SAo(NLETrackType.AUDIO, selectedTrack, null));
                        break;
                    } else {
                        C0SU7.LIZIZ(R.string.__res_0x7f110358);
                        break;
                    }
                }
                break;
            case -1353421917:
                if (str.equals("audio_volume")) {
                    InterfaceC744940T3x interfaceC744940T3xLJ3 = LJ();
                    if (interfaceC744940T3xLJ3 != null) {
                        AdvancedEditMobHelperKt.LJJII(interfaceC744940T3xLJ3, C711600Rox.LIZ(LIZLLL()));
                    }
                    LIZJ(new VolumeFragment());
                    break;
                }
                break;
            case -1276722084:
                if (str.equals("audio_desalination")) {
                    InterfaceC744940T3x interfaceC744940T3xLJ4 = LJ();
                    if (interfaceC744940T3xLJ4 != null) {
                        NLETrackSlot selectedTrackSlot2 = LIZLLL().getSelectedTrackSlot();
                        if (selectedTrackSlot2 == null || (extra2 = selectedTrackSlot2.getExtra("slot_extra_music_id")) == null) {
                            extra2 = "";
                        }
                        AdvancedEditMobHelperKt.LIZIZ(interfaceC744940T3xLJ4, C711600Rox.LIZ(LIZLLL()), extra2);
                    }
                    LIZJ(new AudioDesalinationFragment());
                    break;
                }
                break;
            case 784877214:
                if (str.equals("audio_speed")) {
                    InterfaceC744940T3x interfaceC744940T3xLJ5 = LJ();
                    if (interfaceC744940T3xLJ5 != null) {
                        AdvancedEditMobHelperKt.LJJIFFI(interfaceC744940T3xLJ5, C711600Rox.LIZ(LIZLLL()));
                    }
                    LIZJ(new SpeedNormalFragment());
                    break;
                }
                break;
            case 784881291:
                if (str.equals("audio_spilt")) {
                    InterfaceC744940T3x interfaceC744940T3xLJ6 = LJ();
                    if (interfaceC744940T3xLJ6 != null) {
                        AdvancedEditMobHelperKt.LJJJLIIL(interfaceC744940T3xLJ6, C711600Rox.LIZ(LIZLLL()));
                    }
                    NLETrackSlot selectedTrackSlot3 = LIZLLL().getSelectedTrackSlot();
                    if (selectedTrackSlot3 != null) {
                        selectedTrackSlot3.LJJIII(selectedTrackSlot3.LIZLLL());
                    }
                    if (((BaseEditorViewModel) this.LJII.getValue()).splitSlot() && (interfaceC744940T3xLJ = LJ()) != null) {
                        AdvancedEditMobHelperKt.LJJJLL(interfaceC744940T3xLJ, C711600Rox.LIZ(LIZLLL()));
                        break;
                    }
                }
                break;
            case 1455669067:
                if (str.equals("audio_replace")) {
                    NLETrackSlot selectedTrackSlot4 = LIZLLL().getSelectedTrackSlot();
                    if (selectedTrackSlot4 != null && C721520SBv.LJIIZILJ(selectedTrackSlot4)) {
                        NLETrackSlot selectedTrackSlot5 = LIZLLL().getSelectedTrackSlot();
                        if (selectedTrackSlot5 != null && (interfaceC721180SAn3 = this.LIZLLL) != null) {
                            interfaceC721180SAn3.LIZJ(selectedTrackSlot5);
                            break;
                        }
                    } else {
                        NLETrackSlot selectedTrackSlot6 = LIZLLL().getSelectedTrackSlot();
                        if (selectedTrackSlot6 != null) {
                            extra = selectedTrackSlot6.getExtra("slot_extra_music_id");
                        } else {
                            extra = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(extra)) {
                            if (extra != null && (interfaceC721180SAn2 = this.LIZLLL) != null) {
                                interfaceC721180SAn2.LIZLLL(extra);
                                break;
                            }
                        } else {
                            NLETrackSlot selectedTrackSlot7 = LIZLLL().getSelectedTrackSlot();
                            if (selectedTrackSlot7 != null) {
                                String strLJ = NLESegmentAudio.dynamicCast((NLENode) selectedTrackSlot7.LJJLIIIJILLIZJL()).getAVFile().LJ();
                                InterfaceC721180SAn interfaceC721180SAn4 = this.LIZLLL;
                                if (interfaceC721180SAn4 != null) {
                                    Intrinsics.checkNotNull(strLJ);
                                    interfaceC721180SAn4.LIZ(strLJ);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1548862014:
                if (str.equals("audio_copy") && (interfaceC721180SAn = this.LIZLLL) != null) {
                    interfaceC721180SAn.LIZIZ(LIZLLL().getSelectedTrackSlot());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C721170SAm(FragmentActivity activity, InterfaceC721180SAn interfaceC721180SAn) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = interfaceC721180SAn;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 30));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 31));
        this.LJI = CollectionsKt__CollectionsKt.mutableListOf("audio_replace", "audio_volume", "audio_desalination", "audio_spilt", "audio_speed", "audio_delete");
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(activity, 29));
    }
}
