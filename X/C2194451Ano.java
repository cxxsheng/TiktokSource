package X;

import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService;
import com.ss.android.ugc.aweme.player.plugin.event.AudioEventLoggerService;
import com.ss.android.ugc.aweme.player.plugin.event.LunaAudioEventLoggerService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ano, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194451Ano extends C2194471Anq implements IExternalAudioLogService {
    public final LunaAudioEventLoggerService d;
    public final C2195131Aou e;

    @Override // X.C2194471Anq
    public final AudioEventLoggerService LJJJLL() {
        return this.d;
    }

    @Override // X.C2194471Anq
    public final C2194461Anp LJJJLZIJ() {
        return this.e;
    }

    public C2194451Ano() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService
    public final void LJJIJLIJ() {
        LunaAudioEventLoggerService lunaAudioEventLoggerService = this.d;
        lunaAudioEventLoggerService.getClass();
        HashMap<String, String> map = lunaAudioEventLoggerService.f;
        if (map != null) {
            map.remove("play_out_of_mini_page");
        }
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService
    public final void onPageChangeToExternal() {
        LunaAudioEventLoggerService lunaAudioEventLoggerService = this.d;
        lunaAudioEventLoggerService.getClass();
        lunaAudioEventLoggerService.LJJLIIIJJIZ("page_to_external", ActivityStack.isAppBackGround());
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService
    public final void onPageChangeToMiniLuna() {
        LunaAudioEventLoggerService lunaAudioEventLoggerService = this.d;
        lunaAudioEventLoggerService.getClass();
        lunaAudioEventLoggerService.LJJLIIIJJIZ("page_to_mini_luna", ActivityStack.isAppBackGround());
    }

    @Override // X.C2194471Anq, X.InterfaceC2199061AvF
    public final void onRenderStart() {
        AudioEventLoggerService audioEventLoggerService;
        InterfaceC2199861AwX interfaceC2199861AwX = this.c;
        if ((interfaceC2199861AwX instanceof AudioEventLoggerService) && (audioEventLoggerService = (AudioEventLoggerService) interfaceC2199861AwX) != null) {
            audioEventLoggerService.onRenderStart();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService
    public final void LJIJ() {
        LunaAudioEventLoggerService lunaAudioEventLoggerService = this.d;
        lunaAudioEventLoggerService.getClass();
        if (lunaAudioEventLoggerService.f == null) {
            lunaAudioEventLoggerService.f = new HashMap<>();
        }
        HashMap<String, String> map = lunaAudioEventLoggerService.f;
        if (map != null) {
            map.put("play_out_of_mini_page", "im_page");
        }
    }

    @Override // X.C2194471Anq, com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService
    public final void LJJIJIIJI(IAudioLoggerEventService.AudioEventLoggerListener audioEventLoggerListener) {
        this.d.l = audioEventLoggerListener;
    }

    @Override // X.C2194471Anq, X.InterfaceC2192231AkE
    public final void LJIILL(PageContext pageContext) {
        if (pageContext != null) {
            LunaAudioEventLoggerService lunaAudioEventLoggerService = this.d;
            lunaAudioEventLoggerService.getClass();
            lunaAudioEventLoggerService.i = pageContext;
        }
    }

    @Override // X.C2194471Anq
    public final C2195731Aps LJJJLIIL(C2194581Ao1 c2194581Ao1) {
        if (c2194581Ao1 instanceof MDLunaDataSource) {
            return this.d;
        }
        return super.LJJJLIIL(c2194581Ao1);
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IExternalAudioLogService
    public final void setExternalSceneName(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        LunaAudioEventLoggerService lunaAudioEventLoggerService = this.d;
        lunaAudioEventLoggerService.getClass();
        lunaAudioEventLoggerService.g = sceneName;
    }

    @Override // X.C2194471Anq, X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) {
        AudioEventLoggerService audioEventLoggerService;
        InterfaceC2199861AwX interfaceC2199861AwX = this.c;
        if ((interfaceC2199861AwX instanceof AudioEventLoggerService) && (audioEventLoggerService = (AudioEventLoggerService) interfaceC2199861AwX) != null) {
            audioEventLoggerService.play(c18rh);
        }
        boolean z = this.c instanceof C2194461Anp;
        return false;
    }

    public C2194451Ano(HashMap<String, String> map, PageContext pageContext) {
        LunaAudioEventLoggerService lunaAudioEventLoggerService;
        C2195131Aou c2195131Aou;
        super(map);
        if (map == null) {
            lunaAudioEventLoggerService = new LunaAudioEventLoggerService(pageContext, 1);
        } else {
            lunaAudioEventLoggerService = new LunaAudioEventLoggerService(map, pageContext);
        }
        this.d = lunaAudioEventLoggerService;
        if (map == null) {
            c2195131Aou = new C2195131Aou();
        } else {
            c2195131Aou = new C2195131Aou(map);
        }
        this.e = c2195131Aou;
    }
}
