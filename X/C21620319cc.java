package X;

import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService;
import com.ss.ugc.aweme.large_font_mode_impl.service.FeedLargeFontServiceImpl;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.19cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21620319cc implements IFeedLargeFontService {
    public static final C21620319cc LIZIZ = new C21620319cc();
    public final /* synthetic */ IFeedLargeFontService LIZ = FeedLargeFontServiceImpl.LJII();

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    @Deprecated(message = "该函数会将小字处理成 [SCALE_100]，请显示地处理小字模式", replaceWith = @ReplaceWith(expression = "getFeedFontScale", imports = {}))
    public final FeedFontMode LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final InterfaceC1679980ti5 LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final InterfaceC987230bgk LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.ugc.aweme.large_font_mode_api.service.IFeedLargeFontService
    public final InterfaceC1679900thx dataService() {
        return this.LIZ.dataService();
    }
}
