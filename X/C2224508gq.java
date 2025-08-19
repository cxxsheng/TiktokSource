package X;

import Y.ACListenerS3S0201000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.NovelCollectStruct;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2224508gq extends C2224708gs {
    @Override // X.C2224708gs, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d32fb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2224608gr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C2224708gs, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) {
        C2224608gr c2224608gr;
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C2224608gr) && (c2224608gr = (C2224608gr) holder) != null) {
            final NovelCollectStruct novelCollectStruct = (NovelCollectStruct) this.mItems.get(i);
            RemoteImageView remoteImageView = c2224608gr.a;
            String thumbUrl = novelCollectStruct.getThumbUrl();
            String str = "";
            if (thumbUrl == null) {
                thumbUrl = "";
            }
            remoteImageView.setImageURI(thumbUrl);
            DuxTextView duxTextView = c2224608gr.b;
            String name = novelCollectStruct.getName();
            if (name != null) {
                str = name;
            }
            duxTextView.setText(str);
            DuxTextView duxTextView2 = c2224608gr.c;
            Double readProcess = novelCollectStruct.getReadProcess();
            if (readProcess != null && readProcess.doubleValue() != 0.0d) {
                StringBuilder sb = new StringBuilder();
                String str2 = String.format(ResUtilKt.getString(R.string.__res_0x7f111613), Arrays.copyOf(new Object[]{Integer.valueOf(novelCollectStruct.getReadCount()), Integer.valueOf(novelCollectStruct.getSerialCount())}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                sb.append(str2);
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = ResUtilKt.getString(R.string.__res_0x7f1115a8);
            }
            duxTextView2.setText(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2224608gr.itemView, new ACListenerS3S0201000_4(i + 1, this, novelCollectStruct, 10));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c2224608gr.itemView, new View.OnLongClickListener() { // from class: X.08T3
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08T3.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08T3 c08t3, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(c08t3.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ada.ComicCollectAdapter$onBindBasicViewHolder$1$2", "com_ss_android_ugc_aweme_favorites_adapter_ComicCollectAdapter$onBindBasicViewHolder$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C08T2 c08t2 = this.y;
                    if (c08t2 != null) {
                        Intrinsics.checkNotNull(view);
                        c08t2.LIZ(view, i, novelCollectStruct);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            View itemView = c2224608gr.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LLLLZLLIL(itemView, i, novelCollectStruct);
        }
    }

    public static void LLLLZLLLI(NovelCollectStruct novelCollectStruct, String str, int i) {
        String bookId;
        String bookId2;
        String name;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_comic", ProfileManager.VERSION);
        if (novelCollectStruct == null || (bookId = novelCollectStruct.getBookId()) == null) {
            bookId = "";
        }
        eventMapBuilderNewBuilder.appendParam("novel_id", bookId);
        eventMapBuilderNewBuilder.appendParam("is_comic_reader", "0");
        if (novelCollectStruct == null || (bookId2 = novelCollectStruct.getBookId()) == null) {
            bookId2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("book_id", bookId2);
        if (novelCollectStruct == null || (name = novelCollectStruct.getName()) == null) {
            name = "";
        }
        eventMapBuilderNewBuilder.appendParam("book_name", name);
        eventMapBuilderNewBuilder.appendParam("parent_enterfrom", "click_video_history");
        eventMapBuilderNewBuilder.appendParam("module_name", "我的收藏");
        eventMapBuilderNewBuilder.appendParam("rank", i);
        eventMapBuilderNewBuilder.appendParam("page_name", "video_history");
        eventMapBuilderNewBuilder.appendParam("log_id", "");
        eventMapBuilderNewBuilder.appendParam("channel_id", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.adapter.ComicCollectAdapter", "com.ss.android.ugc.aweme.favorites.adapter.ComicCollectAdapter", "comicEventSet", "(Lcom/ss/android/ugc/aweme/profile/model/NovelCollectStruct;Ljava/lang/String;I)V", "0");
    }
}
