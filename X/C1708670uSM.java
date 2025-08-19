package X;

import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.ISmallEmojiService;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import t.TimonTransmit;

/* renamed from: X.0uSM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708670uSM implements Observer<C1708260uRh> {
    public final AwemeReplyEmojiListViewModel a;
    public ViewGroup b;
    public ViewGroup c;
    public Message d;
    public SessionInfo e;
    public final boolean f;
    public final int g;
    public final boolean h;
    public final List<RemoteImageView> i;
    public final List<ViewGroup> j;
    public final List<TextView> k;

    public final void LIZ() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null && viewGroup.getVisibility() != 8) {
            viewGroup.setVisibility(8);
        }
    }

    public final boolean LIZIZ(Message message) {
        if (message != null) {
            if (message.getMsgStatus() == 2 || message.getMsgStatus() == 5) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final View LJ(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) {
            return ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).inflate();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJFF(boolean z) {
        int i;
        for (ViewGroup viewGroup : this.j) {
            C1362860lSb.LIZIZ(0.75f, viewGroup);
            if (z) {
                i = R.drawable.im_bg_reply_emoji_list_wallpaper;
            } else {
                i = R.drawable.im_bg_reply_emoji_list;
            }
            viewGroup.setBackgroundResource(i);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1708260uRh c1708260uRh = (C1708260uRh) obj;
        Message message = this.d;
        if (message != null) {
            if (c1708260uRh != null && message.getMsgId() == c1708260uRh.LIZ && !C1712620uYj.LIZ(message) && C1732790v5G.LJIIIIZZ(message)) {
                List<String> list = c1708260uRh.LIZJ;
                boolean z = c1708260uRh.LIZLLL;
                LIZLLL(c1708260uRh.LJFF, list, c1708260uRh.LJ, z);
                return;
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup == null || viewGroup.getVisibility() != 0) {
                return;
            }
            LIZ();
        }
    }

    public C1708670uSM(AwemeReplyEmojiListViewModel emojiListManager) {
        boolean z;
        Intrinsics.checkNotNullParameter(emojiListManager, "emojiListManager");
        this.a = emojiListManager;
        if (ABImAwemeReplyEmojiExp.LIZ().LJ() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        this.g = ABImAwemeReplyEmojiExp.LIZ().LJ() != 2 ? 3 : 2;
        this.h = ABImAwemeReplyEmojiExp.LIZ().LIZIZ();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
    }

    public final void LIZJ(String str, String str2, String str3, Integer num) {
        String str4;
        String str5;
        Integer numValueOf;
        String str6;
        ShareAwemeContent shareAwemeContent;
        ImBulletViewContent imBulletViewContent;
        SessionInfo sessionInfo = this.e;
        if (sessionInfo == null) {
            return;
        }
        String strValueOf = "";
        if (sessionInfo.isGroupChat()) {
            str4 = "group";
        } else if (!sessionInfo.isSingleChat()) {
            str4 = "";
        } else {
            str4 = "private";
        }
        if (sessionInfo.isSingleChat()) {
            strValueOf = String.valueOf(sessionInfo.getRelationTag());
        }
        if (ABImAwemeReplyEmojiExp.LIZIZ()) {
            str5 = "lite_emoji";
        } else {
            str5 = "system_emoji";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", str4);
        c1849320y7D.LJJIFFI("conversation_id", sessionInfo.getConversationId());
        c1849320y7D.LJJIFFI("relation_tag", strValueOf);
        c1849320y7D.LJJIFFI("emoji_type", str5);
        c1849320y7D.LJJIFFI("emoji_name", str2);
        Message message = this.d;
        String itemId = null;
        if (message != null) {
            numValueOf = Integer.valueOf(message.getMsgType());
        } else {
            numValueOf = null;
        }
        String str7 = "share_video";
        if (numValueOf != null) {
            if (numValueOf.intValue() != 8 && numValueOf.intValue() != 77 && numValueOf.intValue() != 168) {
                if (numValueOf.intValue() == 110) {
                    BaseContent baseContentLIZ = C576640Mcl.LIZ(this.d);
                    if ((baseContentLIZ instanceof ImBulletViewContent) && (imBulletViewContent = (ImBulletViewContent) baseContentLIZ) != null) {
                        itemId = imBulletViewContent.getItemId();
                    }
                } else {
                    if (numValueOf.intValue() == 27) {
                        str7 = "pic";
                    } else if (numValueOf.intValue() == 30) {
                        str7 = UGCMonitor.TYPE_VIDEO;
                    } else if (numValueOf.intValue() == 111) {
                        str7 = "exchange_photo";
                    } else if (numValueOf.intValue() == 116) {
                        str7 = "exchange_video";
                    }
                    str6 = "local";
                }
            } else {
                BaseContent baseContentLIZ2 = C576640Mcl.LIZ(this.d);
                if ((baseContentLIZ2 instanceof ShareAwemeContent) && (shareAwemeContent = (ShareAwemeContent) baseContentLIZ2) != null) {
                    itemId = shareAwemeContent.getItemId();
                }
            }
            str6 = "share_video";
        } else {
            str6 = "local";
        }
        if (IMExtensionsKt.isNonNullOrEmpty(itemId)) {
            c1849320y7D.LJJIFFI("group_id", itemId);
        }
        c1849320y7D.LJJIFFI("video_source", str6);
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, str7);
        if (str3 != null) {
            c1849320y7D.LJJIFFI("emoji_log_id", str3);
        }
        if (num != null) {
            c1849320y7D.LJIL(num.intValue() + 1, "rank");
        }
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public final void LIZLLL(final String str, List list, Map map, boolean z) {
        long msgId;
        String strReplace;
        String strReplace2;
        String str2;
        Context contextLIZJ;
        float fDip2Px;
        Context contextLIZJ2;
        Context contextLIZJ3;
        Context contextLIZJ4;
        long msgId2;
        String str3;
        if (this.b == null) {
            return;
        }
        if (ABImAwemeReplyEmojiExp.LIZIZ()) {
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR c1737240vCR = C1737240vCR.LIZ;
            final ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Emoji emojiLJI = c1737240vCR.LJI((String) it.next(), false);
                if (emojiLJI != null) {
                    arrayList.add(emojiLJI);
                }
            }
            int size = arrayList.size();
            int i = this.g;
            if (size < i) {
                return;
            }
            for (final int i2 = 0; i2 < i; i2++) {
                Object obj = arrayList.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                C555440Ljf c555440Ljf = new C555440Ljf((ImageView) ((ArrayList) this.i).get(i2));
                c555440Ljf.LIZ.setUrlModel(((Emoji) obj).getStaticUrl());
                c555440Ljf.LIZ("cause_AwemeReplyEmojiListViewProxy");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                if (this.f && ((ArrayList) this.k).size() >= this.g) {
                    String displayName = ((Emoji) arrayList.get(i2)).getDisplayName();
                    TextView textView = (TextView) ((ArrayList) this.k).get(i2);
                    if (this.h && map != null && (str3 = (String) map.get(list.get(i2))) != null) {
                        displayName = str3;
                    }
                    textView.setText(displayName);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((ArrayList) this.j).get(i2), new View.OnClickListener() { // from class: X.0uP7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1706660uP7.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1706660uP7 viewOnClickListenerC1706660uP7, View view) {
                        String simpleName;
                        final String conversationId;
                        viewOnClickListenerC1706660uP7.getClass();
                        if (!C1373505Ja.LIZIZ(view, 1200)) {
                            Intrinsics.checkNotNull(view);
                            viewOnClickListenerC1706660uP7.a.LIZJ("chat_video_quick_emoji_click", ((Emoji) arrayList.get(i2)).getDisplayName(), str, Integer.valueOf(i2));
                            final C1708670uSM c1708670uSM = viewOnClickListenerC1706660uP7.a;
                            Object obj2 = arrayList.get(i2);
                            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                            final Emoji emoji = (Emoji) obj2;
                            Context context = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            SessionInfo sessionInfo = c1708670uSM.e;
                            if (sessionInfo != null && (conversationId = sessionInfo.getConversationId()) != null) {
                                new C2348771Gq8(context, new InterfaceC2348781Gq9() { // from class: X.0uSe
                                    @Override // X.InterfaceC2348781Gq9
                                    public final void sendMsg() {
                                        boolean zIsGroupChat;
                                        EmojiContent emojiContentObtain = EmojiContent.obtain(emoji);
                                        Emoji emoji2 = emoji;
                                        emojiContentObtain.emojiFrom = C1730840v27.LIZ(emoji2.getEmojiType(), null, "");
                                        emojiContentObtain.stickerType = emoji2.getStickerType();
                                        Lazy lazy = EmojiBusinessMobHelper.LIZ;
                                        emojiContentObtain.emojiType = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji2.getStickerType()));
                                        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                                        C1708670uSM c1708670uSM2 = c1708670uSM;
                                        if (c1708670uSM2.LIZIZ(c1708670uSM2.d)) {
                                            C1708670uSM c1708670uSM3 = c1708670uSM;
                                            Message message = c1708670uSM3.d;
                                            SessionInfo sessionInfo2 = c1708670uSM3.e;
                                            if (sessionInfo2 != null) {
                                                zIsGroupChat = sessionInfo2.isGroupChat();
                                            } else {
                                                zIsGroupChat = false;
                                            }
                                            ReferenceInfo referenceInfoLIZ = C576740Mcv.LIZ(message, zIsGroupChat);
                                            if (referenceInfoLIZ != null) {
                                                c1743650vMmLIZIZ.LIZ.LJIIJJI = referenceInfoLIZ;
                                            } else {
                                                IMLog.i("ReplyInputManager", "getRefMsgInfo is null");
                                            }
                                        }
                                        c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
                                        c1743650vMmLIZIZ.LJIIJ(emojiContentObtain);
                                        c1708670uSM.getClass();
                                        C1724620us5 c1724620us5 = new C1724620us5();
                                        c1724620us5.LIZIZ = "chat_video_quick_emoji";
                                        HashMap map2 = new HashMap();
                                        map2.put("is_special_effect", ProfileManager.VERSION);
                                        c1724620us5.LJIJI = map2;
                                        c1743650vMmLIZIZ.LJI(c1724620us5);
                                        c1743650vMmLIZIZ.LJII();
                                    }
                                }).sendMsg();
                                c1708670uSM.a.el1();
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1706660uP7.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.awemereplay.AwemeReplyEmojiListViewProxy$showReplyView$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_utils_awemereplay_AwemeReplyEmojiListViewProxy$showReplyView$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel = this.a;
            Message message = this.d;
            if (message != null) {
                msgId2 = message.getMsgId();
            } else {
                msgId2 = 0;
            }
            if (awemeReplyEmojiListViewModel.Zk1(msgId2)) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Emoji) it2.next()).getDisplayName());
                }
                LIZJ("chat_video_quick_emoji_show", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2), str, null);
            }
        } else {
            ISmallEmojiService smallService = EmojiServiceImpl.LJJJJI().getSmallService();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                String str4 = (String) it3.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(str4);
                sb.append(']');
                arrayList3.add(StringBuilderCache.release(sb));
            }
            List<BaseEmoji> listLIZIZ = smallService.LIZIZ(null, arrayList3, Integer.valueOf(this.g));
            int size2 = listLIZIZ.size();
            int i3 = this.g;
            if (size2 < i3) {
                return;
            }
            for (final int i4 = 0; i4 < i3; i4++) {
                EmojiServiceProxy.get().getSmartAdapter().bindBaseEmoji((RemoteImageView) ((ArrayList) this.i).get(i4), listLIZIZ.get(i4));
                if (this.f && ((ArrayList) this.k).size() >= this.g) {
                    String text = listLIZIZ.get(i4).getText();
                    if (text != null) {
                        strReplace2 = new Regex("[\\[\\]]").replace(text, "");
                    } else {
                        strReplace2 = null;
                    }
                    TextView textView2 = (TextView) ((ArrayList) this.k).get(i4);
                    if (this.h && map != null && (str2 = (String) map.get(list.get(i4))) != null) {
                        strReplace2 = str2;
                    }
                    textView2.setText(strReplace2);
                }
                final String text2 = listLIZIZ.get(i4).getText();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) ((ArrayList) this.j).get(i4), new View.OnClickListener() { // from class: X.0uSR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1708720uSR.class.getName());
                            LIZ(this, view);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x00db  */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x0144  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x015e  */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x016f  */
                    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
                    /* JADX WARN: Removed duplicated region for block: B:68:0x019a  */
                    /* JADX WARN: Removed duplicated region for block: B:71:0x01ac  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x01cc  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x01d4  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x01d6  */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x01d8  */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x01db  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x01e4  */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x01ed  */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x01fa  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x01fd  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x0203  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(X.ViewOnClickListenerC1708720uSR r18, android.view.View r19) {
                        /*
                            Method dump skipped, instructions count: 617
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1708720uSR.LIZ(X.0uSR, android.view.View):void");
                    }
                });
            }
            AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel2 = this.a;
            Message message2 = this.d;
            if (message2 != null) {
                msgId = message2.getMsgId();
            } else {
                msgId = 0;
            }
            if (awemeReplyEmojiListViewModel2.Zk1(msgId)) {
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it4 = listLIZIZ.iterator();
                while (it4.hasNext()) {
                    String text3 = ((BaseEmoji) it4.next()).getText();
                    if (text3 != null && (strReplace = new Regex("[\\[\\]]").replace(text3, "")) != null) {
                        arrayList4.add(strReplace);
                    }
                }
                LIZJ("chat_video_quick_emoji_show", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList4), str, null);
            }
        }
        final ViewGroup viewGroup = this.b;
        int iLJ = ABImAwemeReplyEmojiExp.LIZ().LJ();
        if (iLJ != 0) {
            if (iLJ != 1) {
                if (iLJ != 2) {
                    ViewGroup viewGroup2 = this.b;
                    if (viewGroup2 == null || (contextLIZJ4 = viewGroup2.getContext()) == null) {
                        contextLIZJ4 = C1740710vI2.LIZJ();
                    }
                    fDip2Px = UIUtils.dip2Px(contextLIZJ4, 54.0f);
                } else {
                    ViewGroup viewGroup3 = this.b;
                    if (viewGroup3 == null || (contextLIZJ3 = viewGroup3.getContext()) == null) {
                        contextLIZJ3 = C1740710vI2.LIZJ();
                    }
                    fDip2Px = UIUtils.dip2Px(contextLIZJ3, 32.0f);
                }
            } else {
                ViewGroup viewGroup4 = this.b;
                if (viewGroup4 == null || (contextLIZJ2 = viewGroup4.getContext()) == null) {
                    contextLIZJ2 = C1740710vI2.LIZJ();
                }
                fDip2Px = UIUtils.dip2Px(contextLIZJ2, 54.0f);
            }
        } else {
            ViewGroup viewGroup5 = this.b;
            if (viewGroup5 == null || (contextLIZJ = viewGroup5.getContext()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            fDip2Px = UIUtils.dip2Px(contextLIZJ, 54.0f);
        }
        final int i5 = (int) fDip2Px;
        if (viewGroup != null && viewGroup.getVisibility() != 0) {
            if (z) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, i5);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0100000_34(viewGroup, i5, 13));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener(i5, viewGroup) { // from class: X.0uSN
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ View a;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        EventBusWrapper.post(new C1708710uSQ(false));
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.setVisibility(0);
                    }

                    {
                        this.a = viewGroup;
                    }
                });
                valueAnimatorOfInt.setDuration(250L);
                valueAnimatorOfInt.start();
                return;
            }
            EventBusWrapper.post(new C1708710uSQ(true));
            viewGroup.setVisibility(0);
            IMViewExtKt.LIZIZ(viewGroup, i5);
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable(i5) { // from class: X.0uSO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new C1708710uSQ(false));
                }
            }, 200L);
        }
    }
}
