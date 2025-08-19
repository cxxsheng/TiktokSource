package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830070WaY extends C0XF0<C830830Wbm, C830020WaT> {
    public final InterfaceC829820Wa9 b;
    public C849860XFl c;
    public Function2<? super Aweme, ? super Integer, Unit> d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 778));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 777));

    public final int LJII() {
        return ((Number) this.e.getValue()).intValue();
    }

    public C830070WaY(InterfaceC829820Wa9 interfaceC829820Wa9) {
        this.b = interfaceC829820Wa9;
    }

    @Override // X.C0XF0
    public final void LJ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getClass();
        if (!EventBusWrapper.isRegistered(holder)) {
            EventBusWrapper.register(holder);
        }
    }

    @Override // X.C0XF0
    public final void LJFF(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getClass();
        if (EventBusWrapper.isRegistered(holder)) {
            EventBusWrapper.unregister(holder);
        }
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C830830Wbm c830830Wbm) {
        C830020WaT holder = (C830020WaT) viewHolder;
        C830830Wbm watchLaterDataBean = c830830Wbm;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(watchLaterDataBean, "watchLaterDataBean");
        Aweme awemeLIZ = watchLaterDataBean.LIZ();
        if (awemeLIZ != null) {
            holder.bind(awemeLIZ);
        }
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1599, parent, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.width = LJII();
        layoutParams.height = ((Number) this.f.getValue()).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fcz);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams2.width = LJII();
        layoutParams2.height = (int) (LJII() * 1.25d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C830020WaT(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0WaZ
            public final SmartAvatarImageView i;
            public final DuxTextView j;

            @Override // X.C830020WaT
            public final void bind(Aweme aweme) {
                UrlModel avatarThumb;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.bind(aweme);
                User author = aweme.getAuthor();
                String nickname = null;
                if (author != null) {
                    avatarThumb = author.getAvatarThumb();
                } else {
                    avatarThumb = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                lightenImageRequestBuilderLoad.into(this.i);
                lightenImageRequestBuilderLoad.display();
                DuxTextView duxTextView = this.j;
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    nickname = author2.getNickname();
                }
                duxTextView.setText(nickname);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.i = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ci_res_0x7f0ac50e);
                this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4cj_res_0x7f0ac50f);
            }
        };
    }

    @Override // X.C0XF0
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder, List payloads) {
        Boolean bool;
        long j;
        C830020WaT holder = (C830020WaT) viewHolder;
        C830830Wbm item = (C830830Wbm) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            Aweme awemeLIZ = item.LIZ();
            if (awemeLIZ != null) {
                holder.bind(awemeLIZ);
                return;
            }
            return;
        }
        Object obj2 = payloads.get(0);
        if (!(obj2 instanceof Boolean) || (bool = (Boolean) obj2) == null || !bool.booleanValue()) {
            return;
        }
        holder.getClass();
        Aweme awemeLIZ2 = item.LIZ();
        if (awemeLIZ2 == null) {
            return;
        }
        PlayProgressStruct playProgressStruct = awemeLIZ2.playProgress;
        if (playProgressStruct != null) {
            j = playProgressStruct.playProgress;
        } else {
            j = 0;
        }
        int i = (int) j;
        AppCompatSeekBar appCompatSeekBar = holder.d;
        if (appCompatSeekBar == null) {
            return;
        }
        appCompatSeekBar.setProgress(i);
    }
}
