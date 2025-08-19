package X;

import Y.ACListenerS36S0300000_38;
import android.net.Uri;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.EndorsementInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaLinkTag;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.identityTags.PandaIdentityTags;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.IdentityTagsSwitchSettings;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.File;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.10Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19283710Po extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent> {
    public LinearLayout d;
    public LinearLayout e;
    public final Set<Integer> f = new HashSet();

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderInfoArea";
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() throws JSONException {
        LJJLJLI(null);
        ((HashSet) this.f).clear();
    }

    public final String getPreviousPage() {
        if (LJJJIL().getArguments() != null) {
            Bundle arguments = LJJJIL().getArguments();
            String string = arguments.getString("enter_from");
            if (TextUtils.isEmpty(string)) {
                return arguments.getString("from");
            }
            return string;
        }
        return "";
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) throws JSONException {
        LJJLJLI(user);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (!((PandaEventViewModel.PageVisibleChangedEvent) obj).isVisible()) {
            ((HashSet) this.f).clear();
        }
    }

    public static EventMapBuilder LJJLJ(User user) {
        String profileRoleId;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (user == null || (profileRoleId = user.getProfileRoleId()) == null) {
            return eventMapBuilder;
        }
        if (!profileRoleId.contains("00556") && !profileRoleId.contains("00557")) {
            if (profileRoleId.contains("00458")) {
                eventMapBuilder.appendParam("pro_user_id", user.getUid());
                eventMapBuilder.appendParam("local_life_user_type", "professioner");
            }
            return eventMapBuilder;
        }
        eventMapBuilder.appendParam("assi_user_id", user.getUid());
        eventMapBuilder.appendParam("local_life_user_type", "assistant");
        eventMapBuilder.appendParam("to_user_id", user.getUid());
        return eventMapBuilder;
    }

    public final void LJJLJLI(User user) throws JSONException {
        int i;
        int i2;
        Uri uriFromFile;
        String lightIconUrl;
        String content;
        int iIntValue;
        String str;
        String str2;
        String aid;
        int i3;
        TextUtils.TruncateAt truncateAt;
        if (this.d != null && LJJIJIIJI() != null && isViewValid()) {
            if (user != null && !C410370FwG.LIZ(user.endorsementInfoList)) {
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    int size = user.endorsementInfoList.size();
                    i = R.id.icon;
                    i2 = R.id.text;
                    uriFromFile = null;
                    if (i5 >= size) {
                        break;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    marginLayoutParams.bottomMargin = PandaViewUtils.LJIIL(6.0f);
                    LinearLayout linearLayout = this.d;
                    FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                    EndorsementInfo endorsementInfo = user.endorsementInfoList.get(i5);
                    View viewInflate = View.inflate(fragmentActivityLJJIJIIJI, R.layout.__res_0x7f0d2bd3, null);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zc3);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.n3t);
                    if (ProfileLargeFontRefineExp.LIZ()) {
                        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
                        textView.setTextSize(i4, profileLargeFontModeUtil.LIZIZ(14, 2, 3));
                        LayoutParamExtensionsKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, profileLargeFontModeUtil.LIZIZ(16, 2, 4));
                        LayoutParamExtensionsKt.setLayoutWidth(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, profileLargeFontModeUtil.LIZIZ(16, 2, 4));
                        i3 = 0;
                    } else {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        i3 = 0;
                        textView.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(14));
                        LayoutParamExtensionsKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ProfileLargeFontModeUtil.LJIILIIL(16));
                        LayoutParamExtensionsKt.setLayoutWidth(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, ProfileLargeFontModeUtil.LJIILIIL(16));
                    }
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    textView2.setTextSize(i3, ProfileLargeFontModeUtil.LJIILIIL(12));
                    LayoutParamExtensionsKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, ProfileLargeFontModeUtil.LJIILIIL(12));
                    LayoutParamExtensionsKt.setLayoutWidth(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, ProfileLargeFontModeUtil.LJIILIIL(12));
                    int linkBreakType = endorsementInfo.getLinkBreakType();
                    if (linkBreakType != 0) {
                        if (linkBreakType != 1) {
                            truncateAt = TextUtils.TruncateAt.END;
                        } else {
                            truncateAt = TextUtils.TruncateAt.MIDDLE;
                        }
                    } else {
                        truncateAt = TextUtils.TruncateAt.END;
                    }
                    textView.setEllipsize(truncateAt);
                    linearLayout.addView(viewInflate, marginLayoutParams);
                    i5++;
                    i4 = 0;
                }
                for (int i6 = 0; i6 < this.d.getChildCount(); i6++) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i6).setVisibility(8);
                }
                int i7 = 0;
                while (i7 < user.endorsementInfoList.size()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.d, i7);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(0);
                    final EndorsementInfo endorsementInfo2 = user.endorsementInfoList.get(i7);
                    if (TiktokSkinHelper.isNightMode()) {
                        lightIconUrl = endorsementInfo2.getDarkIconUrl();
                    } else {
                        lightIconUrl = endorsementInfo2.getLightIconUrl();
                    }
                    if (!TextUtils.isEmpty(lightIconUrl)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i).setVisibility(0);
                        if (lightIconUrl != null && lightIconUrl.length() != 0) {
                            ResourceInfo resourceInfoLoadSync = ResourceLoader.INSTANCE.with("default_bid", "default_bid").loadSync(lightIconUrl, new TaskConfig(""));
                            if (resourceInfoLoadSync != null && resourceInfoLoadSync.getFilePath() != null) {
                                String filePath = resourceInfoLoadSync.getFilePath();
                                Intrinsics.checkNotNull(filePath);
                                uriFromFile = Uri.fromFile(new File(filePath));
                            } else {
                                uriFromFile = Uri.parse(lightIconUrl);
                            }
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uriFromFile);
                        lightenImageRequestBuilderLIZJ.intoImageView((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i));
                        lightenImageRequestBuilderLIZJ.display();
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i).setVisibility(8);
                    }
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i2)).setText(endorsementInfo2.getText());
                    ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new AccessibilityDelegateCompat() { // from class: X.107w
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                            String text = endorsementInfo2.getText();
                            if (!TextUtils.isEmpty(endorsementInfo2.getAction())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(text);
                                sb.append("按钮");
                                text = StringBuilderCache.release(sb);
                            }
                            accessibilityNodeInfoCompat.setContentDescription(text);
                        }
                    });
                    if (!((HashSet) this.f).contains(Integer.valueOf(endorsementInfo2.getEndorsementType()))) {
                        C19348710g6 c19348710g6 = new C19348710g6();
                        if (LJJJJLL() != null) {
                            c19348710g6 = LJJJJLL();
                        }
                        String str3 = "personal_homepage";
                        if (LJJJLIIL()) {
                            str = "personal_homepage";
                        } else {
                            str = "others_homepage";
                        }
                        if (endorsementInfo2.getEndorsementType() == 1) {
                            ((HashSet) this.f).add(Integer.valueOf(endorsementInfo2.getEndorsementType()));
                            EventMapBuilder eventMapBuilderLJJLJ = LJJLJ(user);
                            eventMapBuilderLJJLJ.appendParam("author_id", user.getUid());
                            eventMapBuilderLJJLJ.appendParam("enter_from", str);
                            eventMapBuilderLJJLJ.appendParam("link_type", endorsementInfo2.getLinkType());
                            eventMapBuilderLJJLJ.appendParam("extra_ad_type", C1084570eDk.LIZ(c19348710g6.LIZIZ));
                            eventMapBuilderLJJLJ.appendParam("relation_tag", user.getFollowStatus());
                            eventMapBuilderLJJLJ.appendParam("ad_info", C10T0.LIZ(c19348710g6.LIZIZ));
                            Aweme aweme = c19348710g6.LIZIZ;
                            if (aweme != null && aweme.getAid() != null) {
                                aid = c19348710g6.LIZIZ.getAid();
                            } else {
                                aid = "";
                            }
                            eventMapBuilderLJJLJ.appendParam("group_id", aid);
                            eventMapBuilderLJJLJ.appendParam("personal_enter_page", getPreviousPage());
                            eventMapBuilderLJJLJ.appendParam("label_type", "corporate_label");
                            eventMapBuilderLJJLJ.appendParam("to_user_id", user.getUid());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", eventMapBuilderLJJLJ.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "logShowForEndorsement", "(Lcom/ss/android/ugc/aweme/profile/model/EndorsementInfo;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                        }
                        if (endorsementInfo2.getEndorsementType() == 2) {
                            EventMapBuilder eventMapBuilderLJJLJ2 = LJJLJ(user);
                            if (AccountProxyService.userService().isMe(user.getUid())) {
                                str2 = "personal_homepage";
                            } else {
                                str2 = "others_homepage";
                            }
                            eventMapBuilderLJJLJ2.appendParam("enter_from", str2);
                            eventMapBuilderLJJLJ2.appendParam("link_type", endorsementInfo2.getLinkType());
                            eventMapBuilderLJJLJ2.appendParam("label_type", "personal_info_label");
                            eventMapBuilderLJJLJ2.appendParam("author_id", user.getUid());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", eventMapBuilderLJJLJ2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "logShowForEndorsement", "(Lcom/ss/android/ugc/aweme/profile/model/EndorsementInfo;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                        }
                        if (endorsementInfo2.getEndorsementType() == 5) {
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            if (!AccountProxyService.userService().isMe(user.getUid())) {
                                str3 = "others_homepage";
                            }
                            eventMapBuilder.appendParam("enter_from", str3);
                            eventMapBuilder.appendParam("relation_label_type", "loyal_fans");
                            eventMapBuilder.appendParam("author_id", user.getUid());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_label_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea", "logShowForEndorsement", "(Lcom/ss/android/ugc/aweme/profile/model/EndorsementInfo;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                        }
                    }
                    if (!TextUtils.isEmpty(endorsementInfo2.getAction())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.n3t).setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new ACListenerS36S0300000_38(this, endorsementInfo2, user, 13));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.n3t).setVisibility(8);
                    }
                    if (endorsementInfo2.getSubText() != null) {
                        final TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.zc3);
                        EndorsementInfo.SubText subText = endorsementInfo2.getSubText();
                        if (subText != null) {
                            content = subText.getContent();
                        } else {
                            content = null;
                        }
                        if (textView3 != null) {
                            if (subText != null && content != null && content.length() != 0) {
                                final String separator = subText.getSeparator();
                                Integer row = subText.getRow();
                                if (row != null) {
                                    iIntValue = row.intValue();
                                } else {
                                    iIntValue = 5;
                                }
                                if (iIntValue < 1) {
                                    iIntValue = UserPublishActiveness.INVALID_VALUE;
                                }
                                if (separator != null && separator.length() != 0) {
                                    final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) content, new String[]{separator}, false, 0, 6, (Object) null));
                                    if (mutableList.size() >= 2) {
                                        final String str4 = content;
                                        final int i8 = iIntValue;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(textView3.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08XS
                                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                            public final void onGlobalLayout() {
                                                Layout layout = textView3.getLayout();
                                                if (layout == null) {
                                                    return;
                                                }
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(textView3.getViewTreeObserver(), this);
                                                int lineCount = layout.getLineCount();
                                                int i9 = i8;
                                                if (lineCount > i9) {
                                                    int lineStart = layout.getLineStart(i9 - 1);
                                                    int length = textView3.getText().length();
                                                    for (int size2 = mutableList.size() - 1; size2 > 0; size2--) {
                                                        List<String> list = mutableList;
                                                        length -= list.remove(RangesKt___RangesKt.coerceAtMost(size2, CollectionsKt__CollectionsKt.getLastIndex(list))).length() + separator.length();
                                                        if (Layout.getDesiredWidth(textView3.getText().subSequence(lineStart, RangesKt___RangesKt.coerceAtLeast(length, lineStart)), textView3.getPaint()) < layout.getWidth()) {
                                                            textView3.setText(CollectionsKt___CollectionsKt.joinToString$default(mutableList, separator, null, null, 0, null, null, 62, null));
                                                            ViewExtensionsKt.LJIIIIZZ(textView3);
                                                            return;
                                                        }
                                                        if (mutableList.size() == 1) {
                                                            TextView textView4 = textView3;
                                                            int i10 = i8;
                                                            List<String> list2 = mutableList;
                                                            textView4.setMaxLines(i10);
                                                            textView4.setEllipsize(TextUtils.TruncateAt.END);
                                                            textView4.setText(list2.get(0));
                                                            ViewExtensionsKt.LJIIIIZZ(textView4);
                                                        }
                                                    }
                                                    return;
                                                }
                                                TextView textView5 = textView3;
                                                String str5 = str4;
                                                textView5.setMaxLines(i9);
                                                textView5.setEllipsize(TextUtils.TruncateAt.END);
                                                textView5.setText(str5);
                                                ViewExtensionsKt.LJIIIIZZ(textView5);
                                            }
                                        });
                                        textView3.setMaxLines(UserPublishActiveness.INVALID_VALUE);
                                        textView3.setText(content);
                                        ViewExtensionsKt.LJII(textView3);
                                    } else {
                                        textView3.setMaxLines(iIntValue);
                                        textView3.setEllipsize(TextUtils.TruncateAt.END);
                                        textView3.setText(content);
                                        ViewExtensionsKt.LJIIIIZZ(textView3);
                                    }
                                } else {
                                    textView3.setMaxLines(iIntValue);
                                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                                    textView3.setText(content);
                                    ViewExtensionsKt.LJIIIIZZ(textView3);
                                }
                            } else {
                                ViewExtensionsKt.makeGone(textView3);
                            }
                        }
                    }
                    i7++;
                    i = R.id.icon;
                    i2 = R.id.text;
                    uriFromFile = null;
                }
                if (user.endorsementInfoList.size() > 0) {
                    this.d.setVisibility(0);
                    return;
                } else {
                    this.d.setVisibility(8);
                    return;
                }
            }
            this.d.setVisibility(8);
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity fragmentActivity) {
        if (viewGroup instanceof LinearLayout) {
            this.e = (LinearLayout) viewGroup;
            LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
            this.d = linearLayout;
            linearLayout.setOrientation(1);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.setMargins(PandaViewUtils.LJIIL(16.0f), 0, PandaViewUtils.LJIIL(16.0f), 0);
            this.e.addView(this.d, marginLayoutParams);
            LinearLayout linearLayout2 = this.d;
            linearLayout2.setId(R.id.uxk);
            SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.ss.android.ugc.aweme.profile.panda.PandaHeaderInfoArea.initView()");
            this.d.setVisibility(8);
            LJJLIIIIJ(C10VJ.class, fragmentActivity, viewGroup);
            LJJLIIIIJ(C19287010Qv.class, fragmentActivity, viewGroup);
            LJJLIIIIJ(C19286910Qu.class, fragmentActivity, viewGroup);
            if (LJJJLIIL()) {
                LJJLIIIIJ(C19287410Qz.class, fragmentActivity, viewGroup);
            } else {
                LJJLIIIIJ(C10R1.class, fragmentActivity, viewGroup);
            }
            LJJLIIIIJ(PandaLinkTag.class, fragmentActivity, viewGroup);
            LJJLIIIIJ(C19268810Jv.class, fragmentActivity, viewGroup);
            if (((Number) IdentityTagsSwitchSettings.LIZ.getValue()).intValue() == 1) {
                LJJLIIIIJ(PandaIdentityTags.class, fragmentActivity, viewGroup);
            }
            LJJLIIJ(this);
            return this.e;
        }
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
