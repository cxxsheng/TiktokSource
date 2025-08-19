package X;

import X.C0XNL;
import X.C812650VnY;
import X.C812660VnZ;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.videonotes.SearchVideoNoteEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Vnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812690Vnc extends RecyclerView.Adapter<C812670Vna> {
    public final Context a;
    public List<String> b;
    public int c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C812690Vnc(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 220, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 125, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SmartImageView smartImageView = new SmartImageView(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreateViewHolder] width: ");
        sb.append(this.c);
        sb.append(" height: ");
        sb.append(this.d);
        C10747042c.LIZ(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(this.c, this.d));
        C0YN2.LJIIJ(smartImageView, 8, true, true, true, true);
        return new C812670Vna(smartImageView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        SmartImageView smartImageView;
        final C812670Vna holder = (C812670Vna) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<String> list = this.b;
        if (list != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            final List<String> dataList = this.b;
            Intrinsics.checkNotNull(dataList);
            holder.getClass();
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            if (i == 0) {
                View view = holder.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(holder.itemView.getLayoutParams());
                marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
            if (i == CollectionsKt__CollectionsKt.getLastIndex(dataList) && i != 0) {
                View view2 = holder.itemView;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(holder.itemView.getLayoutParams());
                marginLayoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
            }
            View view3 = holder.itemView;
            if ((view3 instanceof SmartImageView) && (smartImageView = (SmartImageView) view3) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.videonotes.customdatahandler.VideoNotesImageViewHolder$bind$3$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ViewEventTracker.onViewClick(view4);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view4);
                        } else {
                            OperateMonitor.onClick(view4, VideoNotesImageViewHolder$bind$3$1.class.getName());
                            LIZ(this, view4);
                        }
                    }

                    public static void LIZ(VideoNotesImageViewHolder$bind$3$1 videoNotesImageViewHolder$bind$3$1, View view4) {
                        String simpleName;
                        InterfaceC1659530tB6 interfaceC1659530tB6;
                        FeedPlayerContext feedPlayerContext;
                        videoNotesImageViewHolder$bind$3$1.getClass();
                        if (!NoDoubleClickUtils.isDoubleClick(view4)) {
                            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                            Context context = view4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            iPoiServiceLLJJJJLIIL.galleryClickToPreview(C812660VnZ.LIZ(context), new GalleryPreviewParams(CollectionsKt___CollectionsKt.toMutableList((Collection) dataList), null, null, false, false, false, holder.getAdapterPosition(), true, null, null, null, null, null, null, null, Boolean.TRUE, new ALambdaS903S0100000_19(holder, 577), new ALambdaS850S0100000_19(holder, 552), 32574, null));
                            SearchVideoNoteEvent searchVideoNoteEventH2 = holder.h2("video_note_page_click");
                            if (searchVideoNoteEventH2 != null) {
                                searchVideoNoteEventH2.appendCustomParams("button_type", "click_image");
                                searchVideoNoteEventH2.post();
                            }
                            C812650VnY c812650VnY = (C812650VnY) holder.a.getValue();
                            if (c812650VnY != null) {
                                c812650VnY.c = holder.getAdapterPosition();
                            }
                            VideoItemParams videoItemParams = (VideoItemParams) holder.b.getValue();
                            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                feedPlayerContext.LJJIJIL(videoItemParams.getAweme(), false);
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(videoNotesImageViewHolder$bind$3$1.toString());
                                sb.append(',');
                                if (view4 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view4.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.videonotes.customdatahandler.VideoNotesImageViewHolder$bind$3$1", "com_ss_android_ugc_aweme_search_videonotes_customdatahandler_VideoNotesImageViewHolder$bind$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
