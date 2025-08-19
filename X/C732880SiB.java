package X;

import androidx.core.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.TimeEditLayoutV2;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.android.vesdk.VEEditor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732880SiB implements C1ANQ {
    public final InterfaceC732900SiD LIZ;
    public final EditInfoStickerConfigure LIZIZ;
    public final TimeEditLayoutV2 LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final Function0<String> LJ;
    public C0SWV<?> LJFF;

    @Override // X.C1ANQ
    public final void LIZLLL() {
    }

    @Override // X.C1ANQ
    public final void LJI() {
    }

    @Override // X.C1ANQ
    public final void LJIIIZ(C0SWV<?> currentStickerView) {
        Intrinsics.checkNotNullParameter(currentStickerView, "currentStickerView");
    }

    @Override // X.C1ANQ
    public final void LJIIJJI() {
    }

    @Override // X.C1ANQ
    public final void LJ() {
        LJIILLIIL();
    }

    @Override // X.C1ANQ
    public final void LJIIIIZZ() {
        LJIJ();
    }

    @Override // X.C1ANQ
    public final void LJIIJ() {
        LJIJ();
    }

    @Override // X.C1ANQ
    public final void LJIILJJIL() {
        LJIILLIIL();
    }

    @Override // X.C1ANQ
    public final void LJIILL() {
        LJIJI();
    }

    @Override // X.C1ANQ
    public final void LIZ() {
        this.LIZLLL.invoke(Boolean.FALSE);
    }

    @Override // X.C1ANQ
    public final void LJIIL() {
        this.LIZLLL.invoke(Boolean.TRUE);
    }

    @Override // X.C1ANQ
    public final void onVideoPlay() {
        this.LIZ.LIZ(100);
    }

    @Override // X.C1ANQ
    public final void LJFF() {
        this.LIZ.LJIIJJI(this.LJ.invoke(), true);
    }

    @Override // X.C1ANQ
    public final void LIZIZ() {
        this.LIZ.LJLZ(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, this.LJ.invoke());
        this.LIZ.LIZ(100);
    }

    public final void LJIIZILJ() {
        C0SWV<?> c0swv = this.LJFF;
        if (c0swv instanceof C0SVY) {
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.infosticker.StickerDrawItem");
            MobClickBus.LIZ(new C0SXF(this.LIZIZ, ((C0SVY) c0swv).r, LiveAudienceAvatarConfig.DEFAULT));
        } else {
            if (!(c0swv instanceof C733530SjE)) {
                return;
            }
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.TextStickerTimeEditable");
            boolean hasReadTextAudio = ((C733530SjE) c0swv).a.LLIILII().LIZIZ.getHasReadTextAudio();
            EditInfoStickerConfigure editInfoStickerConfigure = this.LIZIZ;
            editInfoStickerConfigure.LJIILLIIL = hasReadTextAudio;
            MobClickBus.LIZ(new C0SXD(editInfoStickerConfigure));
        }
    }

    @Override // X.C1ANQ
    public final void LIZJ() {
        LJIJI();
        LJIL(0, this.LIZ.LJLLILLLL(this.LJ.invoke()), false, false);
        InterfaceC732900SiD interfaceC732900SiD = this.LIZ;
        Long l = this.LIZJ.getVideoEditView().getPlayBoundary().second;
        Intrinsics.checkNotNull(l);
        int iLJJLI = interfaceC732900SiD.LJJLI((int) l.longValue(), this.LJ.invoke());
        this.LIZ.LJLZ(Math.min(iLJJLI, r3.LJJLIIIJ(this.LJ.invoke()) - 1), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, this.LJ.invoke());
    }

    public final void LJIILLIIL() {
        C737430SpW.LIZ("[DefaultStickerTimeEditingListener:handleOnStartSlideChanged]");
        Pair<Long, Long> playBoundary = this.LIZJ.getVideoEditView().getPlayBoundary();
        Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
        InterfaceC732900SiD interfaceC732900SiD = this.LIZ;
        Long l = this.LIZJ.getVideoEditView().getPlayBoundary().first;
        Intrinsics.checkNotNull(l);
        int iLJJLI = interfaceC732900SiD.LJJLI((int) l.longValue(), this.LJ.invoke());
        Long l2 = playBoundary.first;
        Intrinsics.checkNotNull(l2);
        int iMax = Math.max((int) l2.longValue(), 0);
        Long l3 = playBoundary.second;
        Intrinsics.checkNotNull(l3);
        LJIL(iMax, Math.min((int) l3.longValue(), this.LIZ.LJJLIIIJ(this.LJ.invoke()) - 1), true, false);
        this.LIZ.LJLZ(iLJJLI, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, this.LJ.invoke());
    }

    public final void LJIJ() {
        int iLongValue;
        C737430SpW.LIZ("[DefaultStickerTimeEditingListener:onStartSlideChangeEnd]");
        Pair<Long, Long> playBoundary = this.LIZJ.getVideoEditView().getPlayBoundary();
        Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
        InterfaceC732900SiD interfaceC732900SiD = this.LIZ;
        Long l = playBoundary.first;
        if (l != null) {
            iLongValue = (int) l.longValue();
        } else {
            iLongValue = 0;
        }
        this.LIZ.LJLZ(interfaceC732900SiD.LJJLI(iLongValue, this.LJ.invoke()), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, this.LJ.invoke());
        Long l2 = playBoundary.first;
        Intrinsics.checkNotNull(l2);
        int iMax = Math.max((int) l2.longValue(), 0);
        Long l3 = playBoundary.second;
        Intrinsics.checkNotNull(l3);
        LJIL(iMax, Math.min((int) l3.longValue(), this.LIZ.LJJLIIIJ(this.LJ.invoke()) - 1), false, true);
        LJIIZILJ();
    }

    public final void LJIJI() {
        C0SWV<?> c0swv = this.LJFF;
        if (c0swv instanceof C733530SjE) {
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.TextStickerTimeEditable");
            TextStickerModel textStickerModel = ((C733530SjE) c0swv).a.LLIILII().LIZIZ;
            if (textStickerModel.getHasReadTextAudio()) {
                this.LIZJ.getVideoEditView().LJIJJ(textStickerModel.getAudioTrackDuration(), this.LIZ.LJLLILLLL(this.LJ.invoke()));
            } else {
                this.LIZJ.getVideoEditView().LIZJ();
            }
        }
        this.LIZ.pause();
        C0SWV<?> c0swv2 = this.LJFF;
        if (c0swv2 != null) {
            c0swv2.setAlpha(true);
        }
    }

    @Override // X.C1ANQ
    public final void LJII() {
        Pair<Long, Long> playBoundary = this.LIZJ.getVideoEditView().getPlayBoundary();
        Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
        InterfaceC732900SiD interfaceC732900SiD = this.LIZ;
        Long l = playBoundary.second;
        Intrinsics.checkNotNull(l);
        this.LIZ.LJLZ(Math.min(interfaceC732900SiD.LJJLI((int) l.longValue(), this.LJ.invoke()), this.LIZ.LJJLIIIJ(this.LJ.invoke()) - 1), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, this.LJ.invoke());
        Long l2 = playBoundary.first;
        Intrinsics.checkNotNull(l2);
        int iMax = Math.max((int) l2.longValue(), 0);
        Long l3 = playBoundary.second;
        Intrinsics.checkNotNull(l3);
        LJIL(iMax, Math.min((int) l3.longValue(), this.LIZ.LJJLIIIJ(this.LJ.invoke()) - 1), false, false);
        LJIIZILJ();
    }

    @Override // X.C1ANQ
    public final void LJIILIIL(long j) {
        this.LIZ.LJLZ(this.LIZ.LJJLI((int) j, this.LJ.invoke()), VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, this.LJ.invoke());
    }

    public final void LJIJJ(C0SWV<?> c0swv) {
        this.LIZJ.setTimeEditingView(c0swv);
        this.LJFF = c0swv;
        if (c0swv instanceof C733530SjE) {
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.TextStickerTimeEditable");
            TextStickerModel textStickerModel = ((C733530SjE) c0swv).a.LLIILII().LIZIZ;
            if (textStickerModel.getHasReadTextAudio()) {
                this.LIZJ.getVideoEditView().LJIJJ(textStickerModel.getAudioTrackDuration(), this.LIZ.LJLLILLLL(this.LJ.invoke()));
                return;
            }
        } else if (c0swv instanceof C733520SjD) {
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.TextTemplateStickerTimeEditable");
            TextTemplateStickerModel textTemplateStickerModel = ((C733520SjD) c0swv).a.L.LIZIZ;
            if (textTemplateStickerModel.getHasReadTextAudio()) {
                this.LIZJ.getVideoEditView().LJIJJ(textTemplateStickerModel.getAudioTrackDuration(), this.LIZ.LJLLILLLL(null));
                return;
            }
        }
        this.LIZJ.getVideoEditView().LIZJ();
    }

    public final void LJIJJLI(int i, boolean z) {
        if (z) {
            this.LIZJ.getVideoEditView().LJIJI(i, this.LIZ.LJLLILLLL(this.LJ.invoke()));
        } else {
            this.LIZJ.getVideoEditView().LIZJ();
        }
    }

    public final void LJIL(int i, int i2, boolean z, boolean z2) {
        Function5<Integer, TextTemplateStickerModel, Boolean, String, Boolean, Unit> function5LJIIJJI;
        int iLJJLI = this.LIZ.LJJLI(i, this.LJ.invoke());
        C0SWV<?> c0swv = this.LJFF;
        if (c0swv instanceof C733500SjB) {
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.StickerTimeEditable");
            BaseSticker baseSticker = ((C733500SjB) c0swv).a;
            baseSticker.LLIIIILZ(i);
            baseSticker.LLI(i2);
            baseSticker.LLIIIL(i);
            baseSticker.LLIIIJ(i2);
            return;
        }
        if (c0swv instanceof C733520SjD) {
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.TextTemplateStickerTimeEditable");
            C733600SjL c733600SjL = ((C733520SjD) c0swv).a;
            TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
            c733600SjL.LLIIIILZ(i);
            c733600SjL.LLI(i2);
            c733600SjL.LLIIIL(i);
            c733600SjL.LLIIIJ(i2);
            if (z) {
                LJIJJLI(textTemplateStickerModel.getAudioTrackDuration(), textTemplateStickerModel.getHasReadTextAudio());
            }
            C0SWV<?> c0swv2 = this.LJFF;
            Intrinsics.checkNotNull(c0swv2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.TextTemplateStickerTimeEditable");
            InterfaceC733660SjR interfaceC733660SjR = ((C733520SjD) c0swv2).a.M;
            if (interfaceC733660SjR != null && (function5LJIIJJI = interfaceC733660SjR.LJIIJJI()) != null) {
                Integer numValueOf = Integer.valueOf(textTemplateStickerModel.getIndex());
                Boolean bool = Boolean.TRUE;
                function5LJIIJJI.invoke(numValueOf, textTemplateStickerModel, bool, this.LJ.invoke(), bool);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[DefaultStickerTimeEditingListener:updateWhenSelectChange, updateAudioTrack: ");
            sb.append(z2);
            sb.append("  data.hasReadTextAudio: ");
            sb.append(textTemplateStickerModel.getHasReadTextAudio());
            sb.append("  data.audioTrackIndex: ");
            sb.append(textTemplateStickerModel.getAudioTrackIndex());
            sb.append(" actualStartTime: ");
            sb.append(iLJJLI);
            sb.append(", actualStartTime + data.audioTrackDuration: ");
            sb.append(iLJJLI + textTemplateStickerModel.getAudioTrackDuration());
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            this.LIZ.LJIILL().LJ(i, i2, this.LIZ.LJLLILLLL(this.LJ.invoke()), z2, textTemplateStickerModel, this.LJ.invoke());
            return;
        }
        if (c0swv instanceof C733530SjE) {
            Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.TextStickerTimeEditable");
            TextStickerV2 textStickerV2 = ((C733530SjE) c0swv).a;
            textStickerV2.LLIIIILZ(i);
            textStickerV2.LLI(i2);
            textStickerV2.LLIIIL(i);
            textStickerV2.LLIIIJ(i2);
            TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
            if (z) {
                LJIJJLI(textStickerModel.getAudioTrackDuration(), textStickerModel.getHasReadTextAudio());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[DefaultStickerTimeEditingListener:updateWhenSelectChange, updateAudioTrack: ");
            sb2.append(z2);
            sb2.append("  data.hasReadTextAudio: ");
            sb2.append(textStickerModel.getHasReadTextAudio());
            sb2.append("  data.audioTrackIndex: ");
            sb2.append(textStickerModel.getAudioTrackIndex());
            sb2.append(" actualStartTime: ");
            sb2.append(iLJJLI);
            sb2.append(", actualStartTime + data.audioTrackDuration: ");
            sb2.append(iLJJLI + textStickerModel.getAudioTrackDuration());
            C737430SpW.LIZ(StringBuilderCache.release(sb2));
            if (!z2 || !textStickerModel.getHasReadTextAudio()) {
                return;
            }
            this.LIZ.LJIILL().LJIIL(i, this.LIZ.LJLLILLLL(this.LJ.invoke()), textStickerModel, this.LJ.invoke());
            return;
        }
        if (!(c0swv instanceof C733510SjC)) {
            return;
        }
        Intrinsics.checkNotNull(c0swv, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.timeedit.InfoStickerTimeEditable");
        C733480Sj9 c733480Sj9 = ((C733510SjC) c0swv).a;
        c733480Sj9.LLIIIILZ(i);
        c733480Sj9.LLI(i2);
        c733480Sj9.x = i;
        c733480Sj9.y = i2;
        c733480Sj9.LLIIJLIL(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C732880SiB(InterfaceC732900SiD editor, EditInfoStickerConfigure configure, TimeEditLayoutV2 timeEditLayout, Function1<? super Boolean, Unit> onExit, Function0<String> workingPack) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(timeEditLayout, "timeEditLayout");
        Intrinsics.checkNotNullParameter(onExit, "onExit");
        Intrinsics.checkNotNullParameter(workingPack, "workingPack");
        this.LIZ = editor;
        this.LIZIZ = configure;
        this.LIZJ = timeEditLayout;
        this.LIZLLL = onExit;
        this.LJ = workingPack;
    }
}
