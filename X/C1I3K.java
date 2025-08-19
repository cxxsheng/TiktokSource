package X;

import Y.ACListenerS19S0101000_52;
import Y.ACListenerS2S0201000_3;
import Y.ACListenerS41S0100000_3;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui.CacheProgressBar;
import com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui.SwipeMenuLayout;
import com.bytedance.android.livesdkapi.depend.model.live.episode.DefinitionInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3K, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3K extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1I3J a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a.LJI).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((C1I3O) ((ArrayList) this.a.LJI).get(i)).LIZLLL;
    }

    public C1I3K(C1I3J mDataContext) {
        Intrinsics.checkNotNullParameter(mDataContext, "mDataContext");
        this.a = mDataContext;
        mDataContext.getClass();
        mDataContext.LJIIJ = this;
        mDataContext.LIZIZ();
    }

    public static void LLLLLJIL(C08NE c08ne) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("asset://com.ss.android.ies.live.sdk/ttlive_vs_playing.webp");
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44b_res_0x7f0ac96e);
        if (draweeView != null) {
            draweeView.setController(abstractDraweeControllerBuild);
        }
    }

    public final void LLLLLILLIL(C08NE c08ne) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44h_res_0x7f0ac978);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44i_res_0x7f0ac979);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44h_res_0x7f0ac978);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f08659d);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44b_res_0x7f0ac96e);
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        LLLLLJIL(c08ne);
    }

    public static void LLLLIL(String str, C1I3Z c1i3z) {
        HashMap map = new HashMap();
        map.put("enter_from_merge", "personal_homepage");
        map.put("enter_method", "my_download_list");
        map.put("is_vs", ProfileManager.VERSION);
        List<String> list = C1I3I.LIZ;
        if (C1I3I.LJI(c1i3z.LIZIZ, c1i3z.LIZ.LJI)) {
            map.put("vs_watch_record", String.valueOf(C1I3I.LJIIIZ(c1i3z.LIZIZ, c1i3z.LIZ.LJI)));
        }
        map.put("vs_download_status", C1758806nv.LIZ(c1i3z.LIZ.LJIILIIL.LIZJ));
        map.put("vs_downloadlist_episode_id", String.valueOf(c1i3z.LIZ.LJIIJJI));
        String str2 = c1i3z.LIZ.LJII;
        if (str2 == null) {
            str2 = "";
        }
        map.put("vs_downloadlist_screen_clarity", str2);
        C1758806nv.LIZJ(str, map);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup view, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d40c4, view, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1I3W(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d40c1, view, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.1I3Y
                    public final View a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "contentView");
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                    }
                };
            }
            if (this.a.LIZ) {
                i2 = R.layout.__res_0x7f0d40c2;
            } else {
                i2 = R.layout.__res_0x7f0d40c0;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), i2, view, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C08NE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.a.LIZ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(view.getContext()), R.layout.__res_0x7f0d40c3, view, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new C1I3X(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) throws Resources.NotFoundException {
        String strRelease;
        TextView textView;
        String str;
        String str2;
        int i2;
        TextView textView2;
        List<String> urls;
        List<String> urls2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int i3 = ((C1I3O) ((ArrayList) this.a.LJI).get(i)).LIZLLL;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 3) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1I3W) holder).a, R.id._44g_res_0x7f0ac976)).setText(((C1I3O) ((ArrayList) this.a.LJI).get(i)).LIZJ);
                    return;
                }
                return;
            }
            C08NE c08ne = (C08NE) holder;
            C1I3O c1i3o = (C1I3O) ((ArrayList) this.a.LJI).get(i);
            final C1I3Z c1i3z = c1i3o.LIZ;
            if (c1i3z == null) {
                return;
            }
            C1I3C c1i3c = c1i3z.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44c_res_0x7f0ac972);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS19S0101000_52(this, i, 0));
            }
            ImageLoader.LJIIJ((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._430_res_0x7f0ac95f), c1i3z.LIZ.LJFF);
            Long l = c1i3z.LIZ.LJIILJJIL.position;
            if (l != null && l.longValue() != -1) {
                HSImageView hSImageView = new HSImageView(c08ne.a.getContext());
                HSImageView hSImageView2 = new HSImageView(c08ne.a.getContext());
                IImageModel iImageModel = c1i3z.LIZ.LJI().icon;
                if (iImageModel != null && (urls2 = iImageModel.getUrls()) != null && urls2.get(0) != null) {
                    ImageUtil.LJ(hSImageView, c1i3z.LIZ.LJI().icon, 0);
                }
                IImageModel iImageModel2 = c1i3z.LIZ.LJ().icon;
                if (iImageModel2 != null && (urls = iImageModel2.getUrls()) != null && urls.get(0) != null) {
                    ImageUtil.LJ(hSImageView2, c1i3z.LIZ.LJ().icon, 0);
                }
            }
            C1I3C c1i3c2 = c1i3z.LIZ;
            if (c1i3c2 != null) {
                strRelease = c1i3c2.LIZIZ;
                if (strRelease != null && strRelease.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(" | ");
                    strRelease = StringBuilderCache.release(sb);
                }
            } else {
                strRelease = null;
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._43__res_0x7f0ac969);
            if (textView3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(c1i3z.LIZ.LIZJ);
                textView3.setText(StringBuilderCache.release(sb2));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._432_res_0x7f0ac961);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.1I3L
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1I3L.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C1I3L c1i3l, View view) {
                        String simpleName;
                        C1I3U c1i3u;
                        C1I3O c1i3o2;
                        int i4;
                        C1I3K c1i3k = c1i3l.a;
                        C1I3Z c1i3z2 = c1i3z;
                        c1i3k.getClass();
                        C1I3K.LLLLIL("vs_download_episode_delete_click", c1i3z2);
                        C1I3J c1i3j = c1i3l.a.a;
                        int i5 = i;
                        if (i5 < ((ArrayList) c1i3j.LJI).size()) {
                            C1I3O c1i3o3 = (C1I3O) ((ArrayList) c1i3j.LJI).remove(i5);
                            C1I3Z c1i3z3 = c1i3o3.LIZ;
                            if (c1i3z3 != null) {
                                c1i3j.LJII.remove(c1i3z3.LIZ.LIZ);
                                c1i3j.LJIIIZ.remove(c1i3z3.LIZ.LIZ);
                                c1i3j.LJIIIIZZ.remove(c1i3z3.LIZ.LIZ);
                                C1I32 c1i32 = C1I32.LIZ;
                                String mVideoId = c1i3z3.LIZ.LIZ;
                                Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
                                c1i32.cancelDownload(mVideoId);
                            }
                            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = c1i3j.LJIIJ;
                            if (adapter != null) {
                                adapter.notifyItemRemoved(i5);
                            }
                            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter2 = c1i3j.LJIIJ;
                            if (adapter2 != null) {
                                adapter2.notifyItemRangeChanged(i5, ((ArrayList) c1i3j.LJI).size());
                            }
                            if (c1i3j.LIZ) {
                                int i6 = i5 - 1;
                                C1I3O c1i3o4 = (C1I3O) ((ArrayList) c1i3j.LJI).get(i6);
                                if (c1i3o4.LIZLLL == 3) {
                                    if (i5 >= ((ArrayList) c1i3j.LJI).size() || (i4 = (c1i3o2 = (C1I3O) ((ArrayList) c1i3j.LJI).get(i5)).LIZLLL) == 3) {
                                        ((ArrayList) c1i3j.LJI).remove(c1i3o4);
                                        c1i3j.LJFF(i6);
                                    } else if (i4 == 1 && !Intrinsics.areEqual(c1i3o2.LIZJ, c1i3o3.LIZJ)) {
                                        ((ArrayList) c1i3j.LJI).remove(c1i3o4);
                                        c1i3j.LJFF(i6);
                                    }
                                }
                            }
                            if (((ArrayList) c1i3j.LJI).isEmpty() && (c1i3u = c1i3j.LJIIL) != null) {
                                c1i3u.onEmpty();
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(System.currentTimeMillis());
                                sb3.append(",2,");
                                sb3.append(c1i3l.toString());
                                sb3.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb3.append(simpleName);
                                sb3.append(',');
                                sb3.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb3.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ca.ui.ReplayCacheAdapter$bindBasicInfo$2", "com_bytedance_android_livesdk_chatroom_replay_cache_ui_ReplayCacheAdapter$bindBasicInfo$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._43__res_0x7f0ac96a);
            if (swipeMenuLayout != null) {
                swipeMenuLayout.setShowListener(new C0X26() { // from class: X.1I3T
                    @Override // X.C0X26
                    public final void onShow() {
                        C1I3K c1i3k = this.LIZ;
                        C1I3Z c1i3z2 = c1i3z;
                        c1i3k.getClass();
                        C1I3K.LLLLIL("vs_download_episode_delete_show", c1i3z2);
                    }
                });
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setClickable(false);
            }
            int i4 = c1i3c.LJIILIIL.LIZJ;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 5) {
                                if (i4 != 6) {
                                    if (i4 != 7) {
                                        return;
                                    }
                                    LLLLJI(c08ne, c1i3z, c1i3o.LIZIZ, i);
                                    return;
                                }
                                LLLLJI(c08ne, c1i3z, c1i3o.LIZIZ, i);
                                return;
                            }
                            HashMap map = new HashMap();
                            if (this.a.LIZ) {
                                str = "personal_homepage";
                            } else {
                                str = "vs_player_detail";
                            }
                            map.put("enter_from_merge", str);
                            if (this.a.LIZ) {
                                str2 = "my_download_list";
                            } else {
                                str2 = "download_list";
                            }
                            map.put("enter_method", str2);
                            map.put("is_vs", ProfileManager.VERSION);
                            List<String> list = C1I3I.LIZ;
                            if (C1I3I.LJI(c1i3z.LIZIZ, c1i3z.LIZ.LJI)) {
                                map.put("vs_watch_record", String.valueOf(C1I3I.LJIIIZ(c1i3z.LIZIZ, c1i3z.LIZ.LJI)));
                            }
                            map.put("vs_episode_type", "formal");
                            map.put("vs_episode_stage", "record");
                            map.put("video_id", c1i3z.LIZ.LIZ);
                            map.put("vs_episode_id", String.valueOf(c1i3z.LIZ.LJIIJJI));
                            map.put("vs_season_id", c1i3z.LIZ.LJ);
                            map.put("vs_download_status", "download_done");
                            C1758806nv.LIZJ("vs_video_show", map);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44l_res_0x7f0ac97c);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._436_res_0x7f0ac965);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
                            }
                            long j = c1i3z.LIZ.LJIIJJI;
                            C1I3J c1i3j = this.a;
                            long j2 = c1i3j.LJFF;
                            if (j == j2 && j2 != 0 && !c1i3j.LIZ) {
                                LLLLLILLIL(c08ne);
                            } else {
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44i_res_0x7f0ac979);
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44h_res_0x7f0ac978);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
                                }
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44j_res_0x7f0ac97a);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(0);
                            }
                            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_size);
                            if (textView4 != null) {
                                textView4.setText(C1I3I.LJIIIIZZ(c1i3z.LIZ.LJIILIIL.LIZIZ));
                            }
                            if (!C1I3I.LJI(c1i3z.LIZIZ, c1i3z.LIZ.LJI)) {
                                TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_history);
                                if (textView5 != null) {
                                    textView5.setText((CharSequence) null);
                                }
                                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_history_phone);
                                if (imageView2 != null) {
                                    imageView2.setImageDrawable(null);
                                }
                                ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
                                if (imageView3 != null) {
                                    imageView3.setVisibility(0);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setAlpha(0.5f);
                                }
                                ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
                                if (imageView4 != null) {
                                    imageView4.setImageResource(R.drawable.__res_0x7f086c28);
                                }
                            } else {
                                ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_history_phone);
                                if (imageView5 != null) {
                                    imageView5.setVisibility(0);
                                }
                                ImageView imageView6 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_history_phone);
                                if (imageView6 != null) {
                                    if (this.a.LIZ) {
                                        i2 = R.drawable.__res_0x7f086c2f;
                                    } else {
                                        i2 = R.drawable.__res_0x7f086c27;
                                    }
                                    imageView6.setImageResource(i2);
                                }
                                int iLJIIIZ = C1I3I.LJIIIZ(c1i3z.LIZIZ, c1i3z.LIZ.LJI);
                                TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_history);
                                if (textView6 != null) {
                                    String string = c08ne.a.getResources().getString(R.string.__res_0x7f11b2cf);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(iLJIIIZ);
                                    sb3.append('%');
                                    String str3 = String.format(string, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb3)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                    textView6.setText(str3);
                                }
                                ImageView imageView7 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
                                if (imageView7 != null) {
                                    imageView7.setVisibility(0);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setAlpha(0.5f);
                                }
                                ImageView imageView8 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
                                if (imageView8 != null) {
                                    imageView8.setImageResource(R.drawable.__res_0x7f086c28);
                                }
                            }
                            if (!this.a.LIZ || (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._43__res_0x7f0ac969)) == null) {
                                return;
                            }
                            textView2.setMaxLines(2);
                            return;
                        }
                        LLLLJI(c08ne, c1i3z, c1i3o.LIZIZ, i);
                        return;
                    }
                    LLLLJI(c08ne, c1i3z, c1i3o.LIZIZ, i);
                    return;
                }
                LLLLJI(c08ne, c1i3z, c1i3o.LIZIZ, i);
                return;
            }
            Intrinsics.checkNotNull(c1i3c);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44l_res_0x7f0ac97c);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._436_res_0x7f0ac965);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(0);
            }
            long j3 = c1i3c.LJIIJJI;
            long j4 = this.a.LJFF;
            if (j3 == j4 && j4 != 0) {
                LLLLLILLIL(c08ne);
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44h_res_0x7f0ac978);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setVisibility(8);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44j_res_0x7f0ac97a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13.setVisibility(4);
            }
            TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_history);
            if (textView7 != null) {
                textView7.setText((CharSequence) null);
            }
            ImageView imageView9 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_history_phone);
            if (imageView9 != null) {
                imageView9.setImageResource(0);
            }
            TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_size);
            if (textView8 != null) {
                textView8.setText(C1I3I.LJIIIIZZ(c1i3c.LJIILIIL.LIZIZ));
            }
            ImageView imageView10 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
            if (imageView10 != null) {
                imageView10.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14.setAlpha(1.0f);
            }
            ImageView imageView11 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
            if (imageView11 != null) {
                imageView11.setImageResource(R.drawable.__res_0x7f086c21);
            }
            if (!this.a.LIZ || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._43__res_0x7f0ac969)) == null) {
                return;
            }
            textView.setMaxLines(2);
            return;
        }
        String str4 = null;
        C1I3X c1i3x = (C1I3X) holder;
        TextView textView9 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1i3x.a, R.id._431_res_0x7f0ac960);
        DefinitionInfo definitionInfo = this.a.LIZIZ;
        if (definitionInfo != null) {
            str4 = definitionInfo.text;
        }
        textView9.setText(str4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1i3x.a, new ACListenerS41S0100000_3(this, 114));
    }

    public final void LLLLLIL(C08NE c08ne, int i, boolean z) {
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44h_res_0x7f0ac978);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44h_res_0x7f0ac978);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if (z) {
                i2 = R.drawable.__res_0x7f08659d;
            } else if (this.a.LIZ) {
                i2 = R.drawable.__res_0x7f08659e;
            } else {
                i2 = R.drawable.__res_0x7f08659c;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(i2);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44i_res_0x7f0ac979);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44i_res_0x7f0ac979);
        if (imageView2 != null) {
            imageView2.setImageResource(i);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44i_res_0x7f0ac979);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(0.9f);
        }
        if (z) {
            LLLLLJIL(c08ne);
            ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44b_res_0x7f0ac96e);
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44b_res_0x7f0ac96e);
        if (imageView4 == null) {
            return;
        }
        imageView4.setVisibility(8);
    }

    public final void LLLLL(C08NE c08ne, C1I3S c1i3s, boolean z) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        CacheProgressBar cacheProgressBar = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (cacheProgressBar != null) {
            cacheProgressBar.c = true;
            cacheProgressBar.invalidate();
        }
        CacheProgressBar cacheProgressBar2 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (cacheProgressBar2 != null) {
            cacheProgressBar2.setProgressRange(c1i3s.LIZIZ);
        }
        CacheProgressBar cacheProgressBar3 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (cacheProgressBar3 != null) {
            cacheProgressBar3.setCurrentProgress(c1i3s.LIZ);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_ratio);
        if (textView != null) {
            textView.setText(C1I3I.LIZJ(c1i3s.LIZ, c1i3s.LIZIZ));
        }
        LLLLLIL(c08ne, R.drawable.__res_0x7f086c26, z);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
        if (textView2 != null) {
            Resources resources = c08ne.a.getContext().getResources();
            if (this.a.LIZ) {
                i = R.color.__res_0x7f062371;
            } else {
                i = R.color.__res_0x7f06236e;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
        if (textView3 != null) {
            textView3.setText(c08ne.a.getContext().getText(R.string.__res_0x7f11b2cb));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((!payloads.isEmpty()) && (holder instanceof C08NE)) {
            C08NE c08ne = (C08NE) holder;
            C1I3O c1i3o = (C1I3O) ((ArrayList) this.a.LJI).get(i);
            C1I3Z c1i3z = c1i3o.LIZ;
            if (c1i3z != null) {
                C1I3S c1i3s = c1i3z.LIZ.LJIILIIL;
                CacheProgressBar cacheProgressBar = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                if (cacheProgressBar != null) {
                    cacheProgressBar.c = false;
                    cacheProgressBar.invalidate();
                }
                CacheProgressBar cacheProgressBar2 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                if (cacheProgressBar2 != null) {
                    cacheProgressBar2.setProgressRange(c1i3s.LIZIZ);
                }
                CacheProgressBar cacheProgressBar3 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                if (cacheProgressBar3 != null) {
                    cacheProgressBar3.setCurrentProgress(c1i3s.LIZ);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_ratio);
                if (textView != null) {
                    textView.setText(C1I3I.LIZJ(c1i3s.LIZ, c1i3s.LIZIZ));
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
                if (textView2 != null) {
                    textView2.setText(C1I3I.LIZLLL(c1i3o.LIZIZ.LIZ));
                    return;
                }
                return;
            }
            return;
        }
        onBindViewHolder(holder, i);
    }

    public final void LLLLJI(C08NE c08ne, C1I3Z c1i3z, C1I3V c1i3v, int i) {
        boolean z;
        int i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._436_res_0x7f0ac965);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44l_res_0x7f0ac97c);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(1.0f);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setClickable(true);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f086c20);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44a_res_0x7f0ac96d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS2S0201000_3(this, i, c1i3z, 2));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._44j_res_0x7f0ac97a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(4);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id._43__res_0x7f0ac969);
        if (textView != null) {
            textView.setLines(1);
        }
        C1I3C c1i3c = c1i3z.LIZ;
        C1I3S c1i3s = c1i3c.LJIILIIL;
        long j = c1i3c.LJIIJJI;
        long j2 = this.a.LJFF;
        if (j == j2 && j2 != 0) {
            z = true;
        } else {
            z = false;
        }
        int i3 = c1i3s.LIZJ;
        int i4 = R.color.__res_0x7f062376;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 6) {
                        if (i3 == 7) {
                            Intrinsics.checkNotNull(c1i3s);
                            LLLLL(c08ne, c1i3s, z);
                            return;
                        }
                        return;
                    }
                    if (c1i3s.LIZLLL == 32) {
                        Intrinsics.checkNotNull(c1i3s);
                        LLLLL(c08ne, c1i3s, z);
                        return;
                    }
                    Intrinsics.checkNotNull(c1i3s);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(0);
                    }
                    CacheProgressBar cacheProgressBar = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                    if (cacheProgressBar != null) {
                        cacheProgressBar.c = true;
                        cacheProgressBar.invalidate();
                    }
                    CacheProgressBar cacheProgressBar2 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                    if (cacheProgressBar2 != null) {
                        cacheProgressBar2.setProgressRange(c1i3s.LIZIZ);
                    }
                    CacheProgressBar cacheProgressBar3 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                    if (cacheProgressBar3 != null) {
                        cacheProgressBar3.setCurrentProgress(c1i3s.LIZ);
                    }
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_ratio);
                    if (textView2 != null) {
                        textView2.setText(C1I3I.LIZJ(c1i3s.LIZ, c1i3s.LIZIZ));
                    }
                    LLLLLIL(c08ne, R.drawable.__res_0x7f086c23, z);
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
                    if (textView3 != null) {
                        Resources resources = c08ne.a.getContext().getResources();
                        if (this.a.LIZ) {
                            i2 = R.color.__res_0x7f062371;
                        } else {
                            i2 = R.color.__res_0x7f06236e;
                        }
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
                    }
                    TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
                    if (textView4 == null) {
                        return;
                    }
                    textView4.setText(c08ne.a.getContext().getText(R.string.__res_0x7f11b2c3));
                    return;
                }
                Intrinsics.checkNotNull(c1i3s);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(0);
                }
                CacheProgressBar cacheProgressBar4 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                if (cacheProgressBar4 != null) {
                    cacheProgressBar4.c = true;
                    cacheProgressBar4.invalidate();
                }
                CacheProgressBar cacheProgressBar5 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                if (cacheProgressBar5 != null) {
                    cacheProgressBar5.setProgressRange(c1i3s.LIZIZ);
                }
                CacheProgressBar cacheProgressBar6 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
                if (cacheProgressBar6 != null) {
                    cacheProgressBar6.setCurrentProgress(c1i3s.LIZ);
                }
                TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_ratio);
                if (textView5 != null) {
                    textView5.setText(C1I3I.LIZJ(c1i3s.LIZ, c1i3s.LIZIZ));
                }
                LLLLLIL(c08ne, R.drawable.__res_0x7f086c25, z);
                TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
                if (textView6 != null) {
                    Resources resources2 = c08ne.a.getContext().getResources();
                    if (!this.a.LIZ) {
                        i4 = R.color.__res_0x7f06236d;
                    }
                    textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, i4));
                }
                TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
                if (textView7 == null) {
                    return;
                }
                textView7.setText(c08ne.a.getContext().getResources().getText(R.string.__res_0x7f11b2ce));
                return;
            }
            Intrinsics.checkNotNull(c1i3s);
            LLLLL(c08ne, c1i3s, z);
            return;
        }
        Intrinsics.checkNotNull(c1i3s);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
        }
        CacheProgressBar cacheProgressBar7 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (cacheProgressBar7 != null) {
            cacheProgressBar7.c = false;
            cacheProgressBar7.invalidate();
        }
        CacheProgressBar cacheProgressBar8 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (cacheProgressBar8 != null) {
            cacheProgressBar8.setProgressRange(c1i3s.LIZIZ);
        }
        CacheProgressBar cacheProgressBar9 = (CacheProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress);
        if (cacheProgressBar9 != null) {
            cacheProgressBar9.setCurrentProgress(c1i3s.LIZ);
        }
        TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_ratio);
        if (textView8 != null) {
            textView8.setText(C1I3I.LIZJ(c1i3s.LIZ, c1i3s.LIZIZ));
        }
        LLLLLIL(c08ne, R.drawable.__res_0x7f086c22, z);
        TextView textView9 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
        if (textView9 != null) {
            Resources resources3 = c08ne.a.getResources();
            if (!this.a.LIZ) {
                i4 = R.color.__res_0x7f06236d;
            }
            textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, i4));
        }
        TextView textView10 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08ne.a, R.id.vs_cache_progress_detail);
        if (textView10 == null) {
            return;
        }
        textView10.setText(C1I3I.LIZLLL(c1i3v.LIZ));
    }
}
