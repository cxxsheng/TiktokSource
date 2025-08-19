package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.miniluna.LunaExtService;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Atp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2198181Atp extends RecyclerView.ViewHolder implements InterfaceC2199311Ave {
    public final AnonymousClass0593 a;
    public final View b;
    public final RemoteImageView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final CheckableImageView g;
    public boolean h;

    @Override // X.InterfaceC2199311Ave
    public final void LLZZ() {
        this.h = !this.h;
        this.g.LJI();
    }

    public final void j2() {
        int i;
        String string;
        if (this.h) {
            i = R.drawable.__res_0x7f08509d;
        } else {
            i = R.drawable.__res_0x7f08509e;
        }
        CheckableImageView checkableImageView = this.g;
        if (checkableImageView != null) {
            checkableImageView.setImageResource(i);
        }
        if (this.h) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            string = context.getString(R.string.__res_0x7f116f89);
        } else {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            string = context2.getString(R.string.__res_0x7f116f8a);
        }
        Intrinsics.checkNotNull(string);
        CheckableImageView checkableImageView2 = this.g;
        if (checkableImageView2 != null) {
            checkableImageView2.setContentDescription(string);
        }
    }

    @Override // X.InterfaceC2199311Ave
    public void H(Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
    }

    public final void h2(Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, track, 1304));
        }
        String strLIZIZ = LunaExtService.LIZLLL().LIZIZ(track);
        RemoteImageView remoteImageView = this.c;
        if (remoteImageView != null) {
            remoteImageView.setImageURI(strLIZIZ);
        }
        RemoteImageView remoteImageView2 = this.c;
        if (remoteImageView2 != null) {
            remoteImageView2.setImportantForAccessibility(2);
        }
        i2(track);
        this.h = track.isCollected();
        j2();
        CheckableImageView checkableImageView = this.g;
        if (checkableImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkableImageView, new ACListenerS16S0200000_2(this, track, 1303));
        }
        CheckableImageView checkableImageView2 = this.g;
        if (checkableImageView2 != null) {
            checkableImageView2.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.1Atr
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    if (i == 1) {
                        this.LIZ.j2();
                    }
                }
            });
        }
    }

    public void i2(Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            duxTextView.setText(track.getName());
        }
        DuxTextView duxTextView2 = this.e;
        if (duxTextView2 != null) {
            String allArtistName = track.getAllArtistName("\u200b, ");
            String name = track.getAlbum().getName();
            if (allArtistName.length() > 0 && name.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(allArtistName);
                sb.append(" · ");
                sb.append(name);
                allArtistName = StringBuilderCache.release(sb);
            } else if (allArtistName.length() <= 0) {
                if (name.length() > 0) {
                    allArtistName = name;
                } else {
                    allArtistName = "";
                }
            }
            duxTextView2.setText(allArtistName);
        }
        Long lValueOf = Long.valueOf(track.getDuration());
        if (lValueOf.longValue() > 0) {
            long jLongValue = lValueOf.longValue();
            DuxTextView duxTextView3 = this.f;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(0);
            }
            DuxTextView duxTextView4 = this.f;
            if (duxTextView4 != null) {
                duxTextView4.setText(MusicServiceV2Impl.LIZJ().LJJI(jLongValue));
                return;
            }
            return;
        }
        DuxTextView duxTextView5 = this.f;
        if (duxTextView5 == null) {
            return;
        }
        duxTextView5.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198181Atp(View itemView, AnonymousClass0593 interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        this.c = remoteImageView;
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1pd_res_0x7f0ab42e);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yxz);
        CheckableImageView checkableImageView = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_w);
        this.g = checkableImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_play);
        if (remoteImageView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            ProfileLargeFontModeUtil.LJJ(ProfileLargeFontModeUtil.LJIILJJIL(), remoteImageView);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            ProfileLargeFontModeUtil.LJJ(ProfileLargeFontModeUtil.LJIILJJIL(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        if (checkableImageView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            ProfileLargeFontModeUtil.LJJ(ProfileLargeFontModeUtil.LJIILJJIL(), checkableImageView);
            int iLIZJ = C817760Vvn.LIZJ(R.dimen.__res_0x7f070976);
            ViewExtensionsKt.LIZIZ(checkableImageView, iLIZJ, iLIZJ, false);
        }
    }
}
