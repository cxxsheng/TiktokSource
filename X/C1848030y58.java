package X;

import android.os.Bundle;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848030y58 implements InterfaceC1754360ve3 {
    public Aweme LIZ;
    public final UIParams LIZIZ;
    public C1752380var LIZJ;
    public C1733260v61 LIZLLL;
    public Bundle LJ;
    public Map<String, String> LJFF;
    public List<String> LJI;
    public LiveData<C0UTU> LJII;
    public String LJIIIIZZ;
    public Map<String, String> LJIIIZ;
    public Map<String, String> LJIIJ;
    public ITipParams LJIIJJI;
    public Function1<? super String, Unit> LJIIL;
    public boolean LJIILIIL;
    public String LJIILJJIL;

    public C1848030y58() {
        this.LIZIZ = new UIParams();
        this.LIZJ = new C1752380var();
        this.LIZLLL = new C1733260v61(0, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public C1848030y58(String str, UrlModel urlModel) {
        UIParams uIParams = new UIParams();
        this.LIZIZ = uIParams;
        this.LIZJ = new C1752380var();
        this.LIZLLL = new C1733260v61(0, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        uIParams.setShowName(str);
        uIParams.setCoverUrlModel(urlModel);
        uIParams.setAuthorLeftStr("给");
        uIParams.setAuthorRightStr("捎句话");
    }

    public C1848030y58(Aweme aweme, UIParams ui, C1752380var send) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(send, "send");
        this.LIZIZ = new UIParams();
        this.LIZJ = new C1752380var();
        this.LIZLLL = new C1733260v61(0, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        this.LIZ = aweme;
        this.LIZIZ = ui;
        this.LIZJ = send;
    }

    public C1848030y58(Aweme aweme, String str, UrlModel urlModel, String str2, String str3) {
        this.LIZIZ = new UIParams();
        this.LIZJ = new C1752380var();
        this.LIZLLL = new C1733260v61(0, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        this.LIZ = aweme;
        this.LIZIZ = new UIParams(urlModel, str2, str, str3);
    }
}
