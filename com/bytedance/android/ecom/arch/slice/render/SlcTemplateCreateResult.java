package com.bytedance.android.ecom.arch.slice.render;

import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes32.dex */
public final class SlcTemplateCreateResult {
    public final SlcTemplateViewInfo LIZ;
    public final SlcElement LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SlcTemplateCreateResult() {
        int i = MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME;
        this(null, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, i);
    }

    public /* synthetic */ SlcTemplateCreateResult(SlcTemplateViewInfo slcTemplateViewInfo, SlcElement slcElement, boolean z, String str, int i) {
        this((i & 1) != 0 ? null : slcTemplateViewInfo, (i & 2) != 0 ? null : slcElement, (i & 4) != 0 ? false : z, 0L, 0, null, (i & 64) != 0 ? null : str, null, null);
    }

    public SlcTemplateCreateResult(SlcTemplateViewInfo slcTemplateViewInfo, SlcElement slcElement, boolean z, long j, int i, String str, String str2, String str3, String str4) {
        this.LIZ = slcTemplateViewInfo;
        this.LIZIZ = slcElement;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = i;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
    }
}
