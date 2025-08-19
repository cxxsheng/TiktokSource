package X;

import Y.ACListenerS7S0201000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.exview.ImImageView;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552370Lei extends RecyclerView.Adapter<C552380Lej> {
    public final String a;
    public final Function2<ChatTheme, Integer, Unit> b;
    public final Function2<ChatTheme, Integer, Unit> c;
    public final List<ChatTheme> d;
    public final Set<String> e;
    public ChatThemeSettingViewModel f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C552380Lej.f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a95, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C552380Lej(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String key;
        int i2;
        String themeItemUrl;
        ChatTheme chatThemeYk1;
        C552380Lej holder = (C552380Lej) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChatTheme chatTheme = (ChatTheme) ((ArrayList) this.d).get(i);
        String key2 = chatTheme.getKey();
        ChatThemeSettingViewModel chatThemeSettingViewModel = this.f;
        if (chatThemeSettingViewModel == null || (chatThemeYk1 = chatThemeSettingViewModel.Yk1()) == null || (key = chatThemeYk1.getKey()) == null) {
            key = this.a;
        }
        boolean zAreEqual = Intrinsics.areEqual(key2, key);
        holder.getClass();
        if (zAreEqual) {
            holder.e.setVisibility(0);
            holder.c.setBackgroundResource(R.drawable.im_bg_chat_theme_image_item);
            holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.TextPrimary));
            ViewExtensionFunctionsKt.setBold(holder.b, true, false);
        } else {
            holder.e.setVisibility(4);
            holder.c.setBackground(null);
            holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.__res_0x7f060198));
            ViewExtensionFunctionsKt.setBold(holder.b, false, false);
        }
        holder.b.setText(chatTheme.getTitle());
        ImImageView imImageView = holder.a;
        if (Intrinsics.areEqual(chatTheme.getLocked(), Boolean.TRUE)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imImageView.setVisibility(i2);
        if (C1865790yXm.LJIILJJIL()) {
            themeItemUrl = chatTheme.getDarkThemeItemUrl();
        } else {
            themeItemUrl = chatTheme.getThemeItemUrl();
        }
        if (themeItemUrl != null && themeItemUrl.length() != 0) {
            RemoteImageView remoteImageView = holder.d;
            if (remoteImageView == null || remoteImageView.getTag() == null || !Intrinsics.areEqual(holder.d.getTag(), themeItemUrl)) {
                RemoteImageView remoteImageView2 = holder.d;
                if (remoteImageView2 != null) {
                    remoteImageView2.setTag(themeItemUrl);
                }
                RemoteImageView remoteImageView3 = holder.d;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(0);
                }
                FrescoLoadParams frescoLoadParams = new C555440Ljf(holder.d).LIZ;
                frescoLoadParams.LIZLLL = themeItemUrl;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
        } else {
            RemoteImageView remoteImageView4 = holder.d;
            if (remoteImageView4 != null) {
                remoteImageView4.setVisibility(8);
            }
        }
        Set<String> set = this.e;
        String key3 = chatTheme.getKey();
        String str = "";
        if (key3 == null) {
            key3 = "";
        }
        if (!set.contains(key3)) {
            Set<String> set2 = this.e;
            String key4 = chatTheme.getKey();
            if (key4 != null) {
                str = key4;
            }
            set2.add(str);
            this.b.invoke(chatTheme, Integer.valueOf(i));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0201000_13(chatTheme, this, i, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C552370Lei(String str, Function2<? super ChatTheme, ? super Integer, Unit> showAction, Function2<? super ChatTheme, ? super Integer, Unit> clickAction) {
        Intrinsics.checkNotNullParameter(showAction, "showAction");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.a = str;
        this.b = showAction;
        this.c = clickAction;
        this.d = new ArrayList();
        this.e = new LinkedHashSet();
    }
}
