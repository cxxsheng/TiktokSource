package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739350vFq extends C1739360vFr {
    public final /* synthetic */ ShareEmojiPanelComponent a;

    public C1739350vFq(ShareEmojiPanelComponent shareEmojiPanelComponent) {
        this.a = shareEmojiPanelComponent;
    }

    public final void LIZ(Emoji emoji) {
        UrlModel animateUrl;
        View view = this.a.LJIIJ;
        boolean z = false;
        if (view != null) {
            view.setVisibility(0);
        }
        LoadParams.Builder builder = new LoadParams.Builder(this.a.LJIIL);
        ShareEmojiPanelComponent shareEmojiPanelComponent = this.a;
        builder.LIZIZ.LJIIJ = "cause_SharePanelBigEmoji";
        if (emoji != null) {
            animateUrl = emoji.getAnimateUrl();
        } else {
            animateUrl = null;
        }
        LoadParams loadParams = builder.LIZIZ;
        loadParams.LIZIZ = animateUrl;
        loadParams.LJII = true;
        if (emoji != null && C1739600vGF.LJ(emoji)) {
            z = true;
        }
        builder.LIZIZ.LJI = z;
        builder.LIZJ(Bitmap.Config.ARGB_8888);
        builder.LIZIZ.LIZLLL = ((Number) shareEmojiPanelComponent.LJJII.getValue()).intValue();
        builder.LIZIZ.LJ = ((Number) shareEmojiPanelComponent.LJJII.getValue()).intValue();
        builder.LIZIZ(true);
        EmojiServiceProxy.get().LJIJI(builder.LIZ());
        if (!this.a.LJIIJJI()) {
            ShareEmojiPanelComponent shareEmojiPanelComponent2 = this.a;
            if (shareEmojiPanelComponent2.LJIL == null) {
                InterfaceC1739370vFs interfaceC1739370vFs = shareEmojiPanelComponent2.LIZ.LJFF;
                if (interfaceC1739370vFs != null) {
                    boolean zLJIILIIL = shareEmojiPanelComponent2.LJIILIIL();
                    ShareEmojiPanelComponent shareEmojiPanelComponent3 = this.a;
                    interfaceC1739370vFs.LIZIZ(shareEmojiPanelComponent3.LJIILJJIL + shareEmojiPanelComponent3.LJIIIZ(), zLJIILIIL);
                }
                ShareEmojiPanelComponent shareEmojiPanelComponent4 = this.a;
                shareEmojiPanelComponent4.LJIILJJIL += shareEmojiPanelComponent4.LJIIIZ();
                ShareEmojiPanelComponent shareEmojiPanelComponent5 = this.a;
                InterfaceC1739370vFs interfaceC1739370vFs2 = shareEmojiPanelComponent5.LIZ.LJFF;
                if (interfaceC1739370vFs2 != null) {
                    interfaceC1739370vFs2.LIZ(shareEmojiPanelComponent5.LJIIIZ(), true);
                }
            }
        }
    }

    @Override // X.InterfaceC1074890dy8
    public final boolean interceptEmojiClick(String emojiText, int i) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        this.a.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("show_method", "share_to_chat");
        mobEvent.onEventV3("click_chat_emoji", c1849320y7DLJI.builder());
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0vFI] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0vFo] */
    @Override // X.InterfaceC1074890dy8
    public final void searchGifWithWord(IBaseEmojiView baseView, String str, int i, String str2) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(baseView, "baseView");
        Context context = this.a.LIZ.LJ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            IImEmojiService emojiService = IMInternalProxy.get().getEmojiService();
            final ShareEmojiPanelComponent shareEmojiPanelComponent = this.a;
            ?? r4 = new InterfaceC1737200vCN() { // from class: X.0vFI
                @Override // X.InterfaceC1737200vCN
                public final void LIZIZ(View view, Emoji emoji) {
                    if (emoji != null) {
                        emoji.setEmojiFromTab("hot");
                    }
                    if (Intrinsics.areEqual(emoji, shareEmojiPanelComponent.LJIL)) {
                        return;
                    }
                    this.LIZ(emoji);
                    shareEmojiPanelComponent.LJIL = emoji;
                }

                @Override // X.InterfaceC1737200vCN
                public final void LIZ(View view, Emoji emoji, Map map) {
                    Long l;
                    long jLongValue;
                    String str3;
                    String str4;
                    int iIntValue;
                    String searchKeyword;
                    Integer num;
                    if (emoji != null) {
                        emoji.setEmojiFromTab("search");
                    }
                    if (Intrinsics.areEqual(emoji, shareEmojiPanelComponent.LJIL)) {
                        return;
                    }
                    this.LIZ(emoji);
                    shareEmojiPanelComponent.LJIL = emoji;
                    Object obj = ((HashMap) map).get("from_emoji_id");
                    Integer numValueOf = null;
                    if (obj instanceof Long) {
                        l = (Long) obj;
                    } else {
                        l = null;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    Object obj2 = ((HashMap) map).get("reply_emoji_id");
                    if (obj2 instanceof String) {
                        str3 = (String) obj2;
                    } else {
                        str3 = null;
                    }
                    Object obj3 = ((HashMap) map).get("search_log_id");
                    if (obj3 instanceof String) {
                        str4 = (String) obj3;
                    } else {
                        str4 = null;
                    }
                    Object obj4 = ((HashMap) map).get("rank");
                    if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    C1739040vFL c1739040vFL = new C1739040vFL();
                    String str5 = shareEmojiPanelComponent.LIZ.LJIIIZ;
                    C1739000vFH c1739000vFH = c1739040vFL.LIZ;
                    c1739000vFH.LIZ = str5;
                    c1739000vFH.LIZLLL = "click_search_result";
                    c1739000vFH.LJJI = false;
                    Lazy lazy = EmojiBusinessMobHelper.LIZ;
                    if (emoji != null) {
                        numValueOf = Integer.valueOf(emoji.getStickerType());
                    }
                    c1739040vFL.LIZ(EmojiBusinessMobHelper.LJJIII(numValueOf));
                    c1739040vFL.LIZ.LJIILLIIL = "share_panel";
                    c1739040vFL.LIZ.LJJIFFI = "search";
                    if (emoji == null || (searchKeyword = emoji.getSearchKeyword()) == null) {
                        searchKeyword = "";
                    }
                    C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
                    c1739000vFH2.LJIJJ = searchKeyword;
                    if (jLongValue != -1) {
                        c1739000vFH2.LJIJ = jLongValue;
                    }
                    if (str3 != null && str3.length() != 0) {
                        c1739040vFL.LIZ.LJIJI = str3;
                    }
                    if (str4 != null && str4.length() != 0) {
                        c1739040vFL.LIZ.LJJII = str4;
                    }
                    C1739000vFH c1739000vFH3 = c1739040vFL.LIZ;
                    BaseEmoji baseEmoji = new BaseEmoji();
                    baseEmoji.LIZLLL = emoji;
                    EmojiBusinessMobHelper.LJIIIZ(12, c1739000vFH3, baseEmoji, iIntValue);
                }
            };
            ?? r5 = new InterfaceC1739320vFn() { // from class: X.0vFo
                @Override // X.InterfaceC1739320vFn
                public final void onCreate() {
                    shareEmojiPanelComponent.LJJIFFI = true;
                }

                @Override // X.InterfaceC1739320vFn
                public final void onDestroy() {
                    shareEmojiPanelComponent.LJJIFFI = false;
                }
            };
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_emoji_choose_params", this.a.LJJ);
            bundle.putString("source", "share");
            emojiService.LJIL(fragmentActivity, r4, r5, bundle, fragmentActivity.getSupportFragmentManager());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    @Override // X.InterfaceC1074890dy8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBigEmojiClick(android.view.View r5, com.ss.android.ugc.aweme.emoji.base.BaseEmoji r6, int r7, int r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r9) {
        /*
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "emoji"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent r0 = r4.a
            boolean r0 = r0.LJIIJ()
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.emoji.model.Emoji r3 = r6.getDetailEmoji()
            com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent r0 = r4.a
            com.ss.android.ugc.aweme.emoji.model.Emoji r0 = r0.LJIL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L21
            return
        L21:
            if (r3 == 0) goto L4e
            int r0 = r3.getEmojiType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L4e
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L43
            java.lang.String r0 = "favorite"
        L36:
            if (r3 == 0) goto L3b
            r3.setEmojiFromTab(r0)
        L3b:
            r4.LIZ(r3)
            com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent r0 = r4.a
            r0.LJIL = r3
        L42:
            return
        L43:
            int r1 = r2.intValue()
            r0 = 10
            if (r1 != r0) goto L4e
            java.lang.String r0 = "store"
            goto L36
        L4e:
            java.lang.String r0 = ""
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1739350vFq.onBigEmojiClick(android.view.View, com.ss.android.ugc.aweme.emoji.base.BaseEmoji, int, int, java.util.Map):void");
    }
}
