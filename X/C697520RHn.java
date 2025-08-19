package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697520RHn implements InterfaceC1826950xX8 {
    public final ShortVideoContext LIZ;

    @Override // X.InterfaceC1826950xX8
    public final Pair<Integer, Integer> LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final BaseShortVideoContext LJ() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJFF() {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJI() {
        return "video_shoot_page";
    }

    @Override // X.InterfaceC1826950xX8
    public final Boolean LJIIIZ() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIIJJI() {
        return "拍摄页_prop_panel_面板_";
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final MvMobModel LJIILL() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIIZILJ() {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIJI(Effect effect) {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIJJ() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJJ() {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJJI() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJJIFFI(Effect effect) {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJJII() {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final Triple<Integer, Integer, Integer> LJJIIJZLJL() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final void T3() {
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean We() {
        return false;
    }

    @Override // X.InterfaceC1826950xX8
    public final String scene() {
        return null;
    }

    @Override // X.InterfaceC1826950xX8
    public final ShortVideoContext LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1826950xX8
    public final Boolean LJIILLIIL() {
        return Boolean.FALSE;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LIZLLL() {
        return this.LIZ.F;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIILJJIL() {
        return this.LIZ.m5;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJJIIZ() {
        return this.LIZ.d;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LIZIZ() {
        return this.LIZ.getEditReportModel().getContentSource();
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJII() {
        return this.LIZ.getEditReportModel().getEnterMethod();
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIIIIZZ() {
        return this.LIZ.getEditReportModel().getShootEnterFrom();
    }

    @Override // X.InterfaceC1826950xX8
    public final Integer LJIJJLI() {
        return Integer.valueOf(this.LIZ.P2);
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIL() {
        return String.valueOf(this.LIZ.getEditReportModel().getDraftId());
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJJIII() {
        String str = this.LIZ.d5;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1826950xX8
    public final Map<String, Map<String, String>> LJLJLJ() {
        return this.LIZ.getEditReportModel().getPresetTrackParamsForEvents();
    }

    @Override // X.InterfaceC1826950xX8
    public final String contentType() {
        return this.LIZ.getEditReportModel().getContentType();
    }

    @Override // X.InterfaceC1826950xX8
    public final String shootWay() {
        return this.LIZ.getEditReportModel().getShootWay();
    }

    public C697520RHn(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIILIIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C697500RHl.LIZ(effect);
    }

    @Override // X.InterfaceC1826950xX8
    public final boolean LJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return Intrinsics.areEqual(C0RXB.LIZJ(this.LIZ, effect), Boolean.TRUE);
    }

    @Override // X.InterfaceC1826950xX8
    public final String LJIJ(C700330RSi c700330RSi) {
        String string;
        String string2;
        String string3;
        String str = "";
        if (c700330RSi == null) {
            return "";
        }
        Bundle bundle = c700330RSi.LJ;
        if (bundle == null || (string = bundle.getString("tab_type")) == null) {
            string = "";
        }
        Bundle bundle2 = c700330RSi.LJ;
        if (bundle2 == null || (string2 = bundle2.getString("search_method")) == null) {
            string2 = "";
        }
        Bundle bundle3 = c700330RSi.LJ;
        if (bundle3 != null && (string3 = bundle3.getString("prop_tab_name")) != null) {
            str = string3;
        }
        Effect effect = c700330RSi.LIZ;
        Bundle bundle4 = c700330RSi.LJ;
        boolean z = true;
        if (bundle4 != null && bundle4.containsKey("prop_tab_name")) {
            if (Intrinsics.areEqual(string, "slide_bar")) {
                return "拍摄页_prop_panel_slider_bar";
            }
            if (string2.length() <= 0) {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("拍摄页_prop_panel_面板_");
                sb.append(string2);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("拍摄页_prop_panel_面板_");
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        if (!C701330RWe.LJJIZ(this.LIZ, effect) && !C701330RWe.LJJIL(this.LIZ, effect)) {
            String str2 = FaceStickerBean.sCurPropSource;
            if (str2 == null) {
                return "other";
            }
            return str2;
        }
        String categoryName = this.LIZ.M6.getCategoryName();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("prop_inspiration_");
        sb3.append(categoryName);
        return StringBuilderCache.release(sb3);
    }

    @Override // X.InterfaceC1826950xX8
    public final Pair<String, String> LJJIIJ(C700330RSi session, String str) {
        String string;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(session, "session");
        Bundle bundle2 = session.LJ;
        if (bundle2 != null) {
            string = bundle2.getString("tab_type");
        } else {
            string = null;
        }
        Effect effect = session.LIZ;
        if (string != null && string.length() != 0) {
            return new Pair<>(null, string);
        }
        if (!Intrinsics.areEqual(C0RXB.LIZJ(this.LIZ, session.LIZ), Boolean.TRUE) || ((str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "prop_panel_", false, 2, (Object) null)) || session.LIZJ != RequestSource.MANUAL_SET || (((bundle = session.LJ) != null && bundle.getBoolean("share_from_green_screen_kit")) || !C0RE4.LJIJJLI(this.LIZ) || !C0RQX.LJIIZILJ(session.LIZ)))) {
            if (!C701330RWe.LJJIZ(this.LIZ, effect) && !C701330RWe.LJJIL(this.LIZ, effect)) {
                return new Pair<>(null, null);
            }
            return new Pair<>(null, "inspiration");
        }
        return new Pair<>("auto", "slide_bar");
    }
}
