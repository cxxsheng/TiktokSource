package X;

import Y.ACListenerS0S1200000_2;
import Y.ACListenerS29S1100000_2;
import Y.ATListenerS253S0000000_26;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.hades.HadesEmojiResManager;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.HadesItemView;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DiggAnimatorInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ChatDiggLayout;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.biz.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0uQ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707300uQ9 implements InterfaceC1707260uQ5 {
    public static final int LJI = DuxUnitExtensionKt.dp2px(24);
    public final Context LIZ;
    public final boolean LIZIZ;
    public final C1355350lGU LIZJ;
    public InterfaceC1449805fB LIZLLL;
    public LikeClickInteractor LJ;
    public final ATListenerS253S0000000_26 LJFF;

    @Override // X.InterfaceC1707260uQ5
    public final void LIZLLL(InterfaceC1702280uI3 interfaceC1702280uI3) {
    }

    @Override // X.InterfaceC1707260uQ5
    public final LikeClickInteractor LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1707260uQ5
    public final int LJFF() {
        if ((C174100eu.LIZ & 1) == 1) {
            return R.layout.__res_0x7f0d18c2;
        }
        return R.layout.__res_0x7f0d18c1;
    }

    @Override // X.InterfaceC1707260uQ5
    public final void LIZIZ(InterfaceC1449805fB interfaceC1449805fB) {
        this.LIZLLL = interfaceC1449805fB;
    }

    @Override // X.InterfaceC1707260uQ5
    public final void LIZJ(LikeClickInteractor likeClickInteractor) {
        this.LJ = likeClickInteractor;
    }

    public C1707300uQ9(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = false;
        C1355350lGU c1355350lGU = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            c1355350lGU = (C1355350lGU) C1727890uxM.LIZ(fragmentActivity).get(C1355350lGU.class);
        }
        this.LIZJ = c1355350lGU;
        this.LJFF = new ATListenerS253S0000000_26(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1707260uQ5
    public final void LJ(HadesItemView hadesItemView, C1720340ulB hadesEmoji, List<C1707120uPr> items, int i, boolean z) throws Resources.NotFoundException {
        boolean z2;
        int i2;
        int i3;
        int screenWidth;
        float f;
        Pair pair;
        boolean z3;
        String uid;
        String uid2;
        boolean z4;
        String strRelease;
        Object obj;
        final String uid3;
        Intrinsics.checkNotNullParameter(hadesItemView, "hadesItemView");
        Intrinsics.checkNotNullParameter(hadesEmoji, "hadesEmoji");
        Intrinsics.checkNotNullParameter(items, "items");
        String text = hadesEmoji.getText();
        boolean z5 = this.LIZIZ;
        if (z5 && z) {
            z2 = true;
            i2 = R.color.__res_0x7f060095;
        } else {
            z2 = false;
            if (z5) {
                i2 = R.color.ConstTextInverse;
            } else {
                i2 = R.color.TextSecondary;
            }
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(hadesItemView.getContext(), i2);
        if (this.LIZIZ) {
            if (z) {
                hadesItemView.setBackgroundResource(R.drawable.im_hades_name_bg_inbubble_sender);
            } else {
                hadesItemView.setBackgroundResource(R.drawable.im_hades_name_bg_inbubble);
            }
        } else if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060112));
            AhaUtil.Companion.getClass();
            gradientDrawable.setCornerRadius(C1865690yXc.LIZ(8.0f));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.BGInput));
            gradientDrawable2.setCornerRadius(C1865690yXc.LIZ(8.0f));
            hadesItemView.setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
        } else {
            hadesItemView.setBackgroundResource(R.drawable.im_hades_name_bg);
            String str = C1720520ulT.LIZ;
            C1720520ulT.LIZLLL(0, hadesItemView);
        }
        if (z2) {
            i3 = R.color.__res_0x7f060078;
        } else if (C1865790yXm.LJIILJJIL()) {
            i3 = R.color.__res_0x7f06002e;
        } else {
            i3 = R.color.__res_0x7f060f29;
        }
        View dividerView = hadesItemView.getDividerView();
        if (dividerView != null) {
            dividerView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(hadesItemView.getContext(), i3));
        }
        DmtTextView contentTextView = hadesItemView.getContentTextView();
        TextPaint paint = contentTextView.getPaint();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        float fMeasureText = paint.measureText("...");
        Context context = contentTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
        if (chatScreenSizeLogic != null) {
            screenWidth = chatScreenSizeLogic.LJIJI();
        } else {
            screenWidth = UIUtils.getScreenWidth(C1740710vI2.LIZIZ());
        }
        int iLIZ = (int) ((screenWidth - DuxUnitExtensionKt.LIZ(192.0f)) + 0.5f);
        if (this.LIZIZ) {
            f = iLIZ - LJI;
        } else {
            f = iLIZ;
        }
        float f2 = f - fMeasureText;
        if ((C174100eu.LIZ & 1) == 1) {
            contentTextView.setMaxWidth(screenWidth);
        }
        Iterator<T> it = items.iterator();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                int i6 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1707120uPr c1707120uPr = (C1707120uPr) next;
                int i7 = C174100eu.LIZ;
                if ((i7 & 1) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                String str2 = "";
                if (z4) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1707120uPr.LJ);
                    if (i4 != i - 1) {
                        str2 = ", ";
                    }
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    if (i4 != 0) {
                        str2 = ", ";
                    }
                    sb2.append(str2);
                    sb2.append(c1707120uPr.LJ);
                    strRelease = StringBuilderCache.release(sb2);
                }
                SpannableString spannableString = new SpannableString(strRelease);
                C1355350lGU c1355350lGU = this.LIZJ;
                if (c1355350lGU != null) {
                    IMUser iMUser = c1707120uPr.LIZ;
                    if (iMUser != null) {
                        uid3 = iMUser.getUid();
                    } else {
                        uid3 = null;
                    }
                    final String str3 = c1707120uPr.LIZLLL;
                    obj = ((LinkedHashMap) c1355350lGU.a).get(uid3);
                    if (obj == null) {
                        obj = new ClickableSpan() { // from class: X.0FYv
                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                ds.setUnderlineText(false);
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                String strLIZ;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                String str4 = uid3;
                                if (str4 == null || str3 == null) {
                                    return;
                                }
                                SecUidOfIMUserManager.LJFF(str4);
                                if (ImAbNewReportV3Experiment.LIZ()) {
                                    String str5 = uid3;
                                    String str6 = str3;
                                    SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(str6);
                                    if (sessionInfoLJJIJ != null) {
                                        strLIZ = C574780MZl.LIZ(sessionInfoLJJIJ);
                                    } else {
                                        strLIZ = null;
                                    }
                                    C1748700vUv.LIZ.LJII(str5, str6, null, false, null, null, strLIZ);
                                } else {
                                    C1748700vUv.LIZ.LJII(uid3, str3, "", false, null, null, "chat");
                                }
                                if (ImAbNewReportV2Experiment.LIZ()) {
                                    EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent(uid3);
                                    String str7 = str3;
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    enterPersonalDetailEvent.LJII(str7, "click_send_fast_emoji_head");
                                    enterPersonalDetailEvent.report();
                                }
                            }
                        };
                        if (uid3 != null && c1355350lGU.a.size() < c1355350lGU.b) {
                            c1355350lGU.a.put(uid3, obj);
                        }
                    }
                } else {
                    obj = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, obj, 0, strRelease.length(), 17);
                spannableStringBuilder.append((CharSequence) spannableString);
                i5++;
                float fMeasureText2 = (int) (paint.measureText(spannableString.toString()) + 0.5f);
                if (fMeasureText2 >= f2) {
                    if ((i7 & 1) == 1 && i > i5) {
                        contentTextView.setMaxWidth(iLIZ);
                    }
                    if ((i7 & 1) == 1 && fMeasureText2 == f2) {
                        spannableStringBuilder.append((CharSequence) "...");
                    }
                    pair = new Pair(spannableStringBuilder, Integer.valueOf(i5));
                } else {
                    f2 -= fMeasureText2;
                    i4 = i6;
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hades: generateText->");
                sb3.append((Object) spannableStringBuilder);
                IMLog.LIZ(StringBuilderCache.release(sb3));
                pair = new Pair(spannableStringBuilder, Integer.valueOf(i5));
                break;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ImHadesGroupView....refresh...get real name ");
        sb4.append(items.size());
        sb4.append(", text = ");
        sb4.append(pair.getFirst());
        IMLog.LIZIZ("guyan", StringBuilderCache.release(sb4));
        CharSequence charSequence = (CharSequence) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        DmtTextView contentTextView2 = hadesItemView.getContentTextView();
        contentTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        contentTextView2.setSelected(z2);
        contentTextView2.setText(charSequence);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append((Object) charSequence);
        sb5.append(", ");
        sb5.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        contentTextView2.setContentDescription(StringBuilderCache.release(sb5));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(contentTextView2, this.LJFF);
        DmtTextView contentExtraNumTextView = hadesItemView.getContentExtraNumTextView();
        if (contentExtraNumTextView != null) {
            contentExtraNumTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            Intrinsics.checkNotNull(text);
            int i8 = i - iIntValue;
            if (i8 > 0) {
                contentExtraNumTextView.setVisibility(0);
                String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114257, Integer.valueOf(i8));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                contentExtraNumTextView.setText(string);
                contentExtraNumTextView.setContentDescription(string);
            } else {
                contentExtraNumTextView.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(contentExtraNumTextView, new ACListenerS29S1100000_2(this, text, 54));
        }
        final RemoteImageView emojiIconView = hadesItemView.getEmojiIconView();
        Iterator<T> it2 = items.iterator();
        while (true) {
            if (it2.hasNext()) {
                IMUser iMUser2 = ((C1707120uPr) it2.next()).LIZ;
                if (iMUser2 != null) {
                    uid2 = iMUser2.getUid();
                } else {
                    uid2 = null;
                }
                if (Intrinsics.areEqual(uid2, C0FQE.LIZ())) {
                    z3 = true;
                    break;
                }
            } else {
                z3 = false;
                break;
            }
        }
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            if (z3) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("取消回复，");
                sb6.append(hadesEmoji.getText());
                sb6.append("，表情");
                emojiIconView.setContentDescription(StringBuilderCache.release(sb6));
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(hadesEmoji.getText());
                sb7.append("，表情");
                emojiIconView.setContentDescription(StringBuilderCache.release(sb7));
            }
        } else {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("取消回复，");
            sb8.append(hadesEmoji.getText());
            sb8.append("，表情");
            emojiIconView.setContentDescription(StringBuilderCache.release(sb8));
        }
        EmojiServiceProxy.get().LJI();
        HadesEmojiResManager.LIZ.LIZJ(emojiIconView, hadesEmoji);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(emojiIconView, new ACListenerS0S1200000_2(this, emojiIconView, text, 34));
        Intrinsics.checkNotNull(text);
        if (Intrinsics.areEqual(text, "[爱心]")) {
            Iterator<T> it3 = items.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                IMUser iMUser3 = ((C1707120uPr) it3.next()).LIZ;
                if (iMUser3 != null) {
                    uid = iMUser3.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(uid, C0FQE.LIZ())) {
                    TimonTransmit.android_view_View_post(emojiIconView, new Runnable() { // from class: X.0uX9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Message message;
                            Long lValueOf;
                            int iIntValue2;
                            DiggAnimatorInfo diggAnimatorInfoLIZ;
                            Message message2;
                            Long lValueOf2;
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(emojiIconView, iArr);
                            Rect rect = new Rect();
                            int i9 = iArr[0];
                            rect.set(i9, iArr[1], emojiIconView.getWidth() + i9, iArr[1] + emojiIconView.getHeight());
                            iArr[0] = iArr[0] + (emojiIconView.getWidth() / 2);
                            int height = iArr[1] + (emojiIconView.getHeight() / 2);
                            iArr[1] = height;
                            LikeClickInteractor likeClickInteractor = this.LJ;
                            if (likeClickInteractor != null) {
                                int i10 = iArr[0];
                                C1711660uXB c1711660uXB = new C1711660uXB(i10, height, rect);
                                C0ITK c0itk = likeClickInteractor.LJ;
                                if (c0itk != null && (message = likeClickInteractor.LIZ.LIZIZ) != null && (lValueOf = Long.valueOf(message.getMsgId())) != null) {
                                    lValueOf.longValue();
                                    Integer num = (Integer) ((LinkedHashMap) c0itk.a).get(lValueOf);
                                    if (num != null && (iIntValue2 = num.intValue()) != 0 && likeClickInteractor.LJI(c1711660uXB)) {
                                        likeClickInteractor.LIZLLL.getClass();
                                        if (iIntValue2 == 1) {
                                            diggAnimatorInfoLIZ = C1711650uXA.LIZ();
                                        } else {
                                            diggAnimatorInfoLIZ = C1711650uXA.LIZ();
                                        }
                                        C0ITK c0itk2 = likeClickInteractor.LJ;
                                        if (c0itk2 != null && (message2 = likeClickInteractor.LIZ.LIZIZ) != null && (lValueOf2 = Long.valueOf(message2.getMsgId())) != null) {
                                            lValueOf2.longValue();
                                            c0itk2.a.remove(lValueOf2);
                                        }
                                        if (likeClickInteractor.LJI == null) {
                                            likeClickInteractor.LJI = (ChatDiggLayout) InjectionViewModelKt.LIZIZ(likeClickInteractor.LIZJ, "chatDiggLayout");
                                        }
                                        if (diggAnimatorInfoLIZ != null) {
                                            ChatDiggLayout chatDiggLayout = likeClickInteractor.LJI;
                                            if (chatDiggLayout != null) {
                                                chatDiggLayout.LIZIZ(i10, height, diggAnimatorInfoLIZ);
                                                return;
                                            }
                                            return;
                                        }
                                        ChatDiggLayout chatDiggLayout2 = likeClickInteractor.LJI;
                                        if (chatDiggLayout2 == null) {
                                            return;
                                        }
                                        chatDiggLayout2.LIZ(i10, height);
                                    }
                                }
                            }
                        }
                    });
                    break;
                }
            }
        }
        hadesItemView.setSelected(false);
    }
}
