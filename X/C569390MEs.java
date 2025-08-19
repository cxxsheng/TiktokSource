package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.util.IESUIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569390MEs {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static List LIZIZ(C1147300fqv c1147300fqv) {
        List<C0CYI> listLJ;
        if (c1147300fqv != null) {
            listLJ = c1147300fqv.LJ();
        } else {
            listLJ = null;
        }
        ArrayList arrayList = new ArrayList();
        AppContextManager.INSTANCE.getApplicationContext();
        if (listLJ != null) {
            for (C0CYI c0cyi : listLJ) {
                if (EmojiServiceProxy.get().getSmartAdapter().isValidEmojiText(LIZJ(c0cyi.LIZ())) && arrayList.size() <= 2) {
                    arrayList.add(c0cyi);
                }
            }
        }
        return arrayList;
    }

    public static boolean LJ(String aid, boolean z) {
        if (TextUtils.isEmpty(aid) || z) {
            return false;
        }
        Intrinsics.checkNotNull(aid);
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!(!Keva.getRepo("repo_video_red_packet").getBoolean(aid, false))) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(boolean z, String str, C1147300fqv c1147300fqv) {
        if (!LJ(str, z)) {
            return false;
        }
        ((ArrayList) LIZIZ(c1147300fqv)).size();
        return true;
    }

    public static void LIZ(C1147300fqv c1147300fqv, final boolean z, final Aweme aweme, final ViewGroup viewGroup, ViewGroup viewGroup2) throws Throwable {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final List listLIZIZ = LIZIZ(c1147300fqv);
        ArrayList arrayList = (ArrayList) listLIZIZ;
        if (arrayList.size() != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("emoji list size: ");
            sb.append(arrayList.size());
            ALog.e("lwx", StringBuilderCache.release(sb));
            return;
        }
        boolean z2 = true;
        if ((!arrayList.isEmpty()) && LJ(aweme.getAid(), z)) {
            int i = 0;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            int size = arrayList.size();
            final int i2 = 0;
            while (i2 < size) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(applicationContext, LIZJ(((C0CYI) arrayList.get(i2)).LIZ()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(applicationContext), R.layout.__res_0x7f0d14af, null, z2);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mxm)).setImageDrawable(realDrawable);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins((int) UIUtils.dip2Px(applicationContext, 12.0f), i, (int) UIUtils.dip2Px(applicationContext, 12.0f), i);
                if (viewGroup2 != null) {
                    viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.0dKf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1050420dKf.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1050420dKf viewOnClickListenerC1050420dKf, View view) {
                        String simpleName;
                        String strLIZ = listLIZIZ.get(i2).LIZ();
                        if (strLIZ != null) {
                            boolean z3 = z;
                            List<C0CYI> list = listLIZIZ;
                            int i3 = i2;
                            Aweme aweme2 = aweme;
                            final ViewGroup viewGroup3 = viewGroup;
                            String strLIZIZ = list.get(i3).LIZIZ();
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            C1147140fqf.LIZ(1, "3", strLIZIZ, z3);
                            String content = C569390MEs.LIZJ(strLIZ);
                            final String aid = aweme2.getAid();
                            Intrinsics.checkNotNull(aid);
                            final String strLIZIZ2 = list.get(i3).LIZIZ();
                            Intrinsics.checkNotNullParameter(content, "content");
                            Intrinsics.checkNotNullParameter(aid, "aid");
                            final FragmentActivity fragmentActivity = (FragmentActivity) AppMonitor.INSTANCE.getCurrentActivity();
                            if (fragmentActivity != null) {
                                C1049900dJp c1049900dJp = new C1049900dJp();
                                c1049900dJp.LIZ = aid;
                                c1049900dJp.LJFF(content);
                                c1049900dJp.LIZJ(C1006140cBF.LJI());
                                c1049900dJp.LIZIZ(C16EP.LIZ("inner_push_fast_reply"));
                                CommentService.LIZ.getClass();
                                CommentServiceImpl.LLLL().LJJIJIIJIL(fragmentActivity, c1049900dJp.LJI(), false, new InterfaceC1050410dKe() { // from class: X.0dLL
                                    @Override // X.InterfaceC1050410dKe
                                    public final void LIZJ() {
                                    }

                                    @Override // X.InterfaceC1050410dKe
                                    public final void LIZIZ() {
                                        IESUIUtils.displayToast(fragmentActivity, "评论成功");
                                        View view2 = viewGroup3;
                                        if (view2 != null) {
                                            view2.setVisibility(4);
                                        }
                                        String aid2 = aid;
                                        Intrinsics.checkNotNullParameter(aid2, "aid");
                                        Keva.getRepo("repo_video_red_packet").storeBoolean(aid2, true);
                                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                        String str = "";
                                        eventMapBuilderNewBuilder.appendParam("type", "");
                                        String str2 = strLIZIZ2;
                                        if (str2 != null) {
                                            str = str2;
                                        }
                                        eventMapBuilderNewBuilder.appendParam("expression_tag", str);
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("redpacket_comment_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_publish.shortvideo.emoji.EmojiCommentManager", "com.ss.android.ugc.incentive_publish.shortvideo.emoji.EmojiCommentManager$sendComment$1$1", "onPublishSuccess", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
                                    }

                                    @Override // X.InterfaceC1050410dKe
                                    public final void LIZ(Exception exc) {
                                        IESUIUtils.displayToast(fragmentActivity, "评论失败");
                                    }
                                });
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ2 = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC1050420dKf.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ2);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.inc5.sho.em.EmojiCommentManager$addEmoji$1$1", "com_ss_android_ugc_incentive_publish_shortvideo_emoji_EmojiCommentManager$addEmoji$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                i2++;
                z2 = true;
                i = 0;
            }
        }
    }
}
