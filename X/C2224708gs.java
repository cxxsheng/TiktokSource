package X;

import Y.ACListenerS3S0201000_4;
import android.R;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.novel.NovelProfileService;
import com.bytedance.novel.open_novel_api.profile.INovelProfileService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.NovelCollectStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2224708gs extends BaseAdapter<NovelCollectStruct> {
    public final String x = "album_id";
    public C08T2 y;
    public int z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (this.z == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
            this.z = typedValue.resourceId;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3301, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2224808gt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        C2224808gt c2224808gt;
        long jLongValue;
        String string;
        boolean z;
        String string2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C2224808gt) && (c2224808gt = (C2224808gt) holder) != null) {
            NovelCollectStruct novelCollectStruct = (NovelCollectStruct) this.mItems.get(i);
            RemoteImageView remoteImageView = c2224808gt.a;
            String thumbUrl = novelCollectStruct.getThumbUrl();
            String string3 = "";
            if (thumbUrl == null) {
                thumbUrl = "";
            }
            remoteImageView.setImageURI(thumbUrl);
            DmtTextView dmtTextView = c2224808gt.b;
            String name = novelCollectStruct.getName();
            if (name == null) {
                name = "";
            }
            dmtTextView.setText(name);
            Intrinsics.checkNotNull(novelCollectStruct);
            if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) novelCollectStruct.getGene()).toString(), "902")) {
                String str = String.format(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a4), Arrays.copyOf(new Object[]{String.valueOf(novelCollectStruct.getReadCount()), String.valueOf(novelCollectStruct.getSerialCount())}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                c2224808gt.d.setText(str);
                c2224808gt.f.setVisibility(8);
                c2224808gt.c.setVisibility(4);
            } else {
                ((C2224808gt) holder).c.setVisibility(0);
                DmtTextView dmtTextView2 = c2224808gt.c;
                String author = novelCollectStruct.getAuthor();
                if (author == null) {
                    author = "";
                }
                Long wordNum = novelCollectStruct.getWordNum();
                if (wordNum != null) {
                    jLongValue = wordNum.longValue();
                } else {
                    jLongValue = 0;
                }
                if (author.length() == 0) {
                    string = "";
                } else {
                    String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(jLongValue / 10000.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    StringBuilder sb = new StringBuilder();
                    if (jLongValue > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        sb.append(author);
                        sb.append(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f111597));
                        sb.append(str2);
                        sb.append("w字");
                    } else if (jLongValue == 0) {
                        sb.append(author);
                        sb.append(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11159b));
                        sb.append(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11159d));
                    } else {
                        sb.append(author);
                        sb.append(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f111597));
                        sb.append(String.valueOf(jLongValue));
                        sb.append("字");
                    }
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                dmtTextView2.setText(string);
                if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) novelCollectStruct.getGene()).toString(), "6")) {
                    DmtTextView dmtTextView3 = c2224808gt.d;
                    if (novelCollectStruct.getReadCount() <= 0) {
                        string2 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a8);
                    } else if (novelCollectStruct.getReadCount() == novelCollectStruct.getSerialCount()) {
                        string2 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a0);
                    } else {
                        string2 = String.format(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11159e), Arrays.copyOf(new Object[]{String.valueOf(novelCollectStruct.getReadCount()), String.valueOf(novelCollectStruct.getSerialCount())}, 2));
                        Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
                    }
                    dmtTextView3.setText(string2);
                } else {
                    Integer bookShelfType = novelCollectStruct.getBookShelfType();
                    if (bookShelfType != null && bookShelfType.intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        DmtTextView dmtTextView4 = c2224808gt.d;
                        Double readProcess = novelCollectStruct.getReadProcess();
                        if (Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) novelCollectStruct.getGene()).toString(), "8")) {
                            string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a5);
                        } else if (readProcess != null) {
                            if (Intrinsics.areEqual(readProcess.toString(), "0.0")) {
                                string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a7);
                            } else if (Intrinsics.areEqual(readProcess.toString(), "1.0")) {
                                if (StringsKt__StringsJVMKt.equals$default(novelCollectStruct.getCreationStatus(), "0", false, 2, null)) {
                                    string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11159a);
                                } else {
                                    string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a1);
                                }
                            } else {
                                string3 = String.format(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f111596), Arrays.copyOf(new Object[]{String.valueOf(novelCollectStruct.getReadCount()), String.valueOf(novelCollectStruct.getSerialCount())}, 2));
                                Intrinsics.checkNotNullExpressionValue(string3, "format(...)");
                            }
                        }
                        dmtTextView4.setText(string3);
                    } else {
                        DmtTextView dmtTextView5 = c2224808gt.d;
                        Double readProcess2 = novelCollectStruct.getReadProcess();
                        if (readProcess2 != null) {
                            if (readProcess2.doubleValue() > 0.0d && Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) novelCollectStruct.getGene()).toString(), "8")) {
                                string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a2);
                            } else if (Intrinsics.areEqual(readProcess2.toString(), "0.0")) {
                                string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a8);
                            } else if (Intrinsics.areEqual(readProcess2.toString(), "1.0")) {
                                if (StringsKt__StringsJVMKt.equals$default(novelCollectStruct.getCreationStatus(), "0", false, 2, null)) {
                                    string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a0);
                                } else {
                                    string3 = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a1);
                                }
                            } else {
                                string3 = String.format(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11159e), Arrays.copyOf(new Object[]{String.valueOf(novelCollectStruct.getReadCount()), String.valueOf(novelCollectStruct.getSerialCount())}, 2));
                                Intrinsics.checkNotNullExpressionValue(string3, "format(...)");
                            }
                        }
                        dmtTextView5.setText(string3);
                    }
                }
            }
            LLLLZIL(novelCollectStruct, "show_book", i + 1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2224808gt.itemView, new ACListenerS3S0201000_4(i, this, novelCollectStruct, 11));
            View itemView = c2224808gt.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LLLLZLLIL(itemView, i, novelCollectStruct);
            if (!Intrinsics.areEqual(novelCollectStruct.getFromKnowledge(), ProfileManager.VERSION) && (!Intrinsics.areEqual(novelCollectStruct.getBookShelfInVisible(), ProfileManager.VERSION))) {
                LLLLZLL(true, c2224808gt, novelCollectStruct);
                return;
            }
            if (!Intrinsics.areEqual(novelCollectStruct.getFromKnowledge(), ProfileManager.VERSION) && !(!Intrinsics.areEqual(novelCollectStruct.getBookShelfInVisible(), ProfileManager.VERSION))) {
                LLLLZLL(false, c2224808gt, novelCollectStruct);
                c2224808gt.g.setText(novelCollectStruct.getBookShelfInVisibleWord());
            } else {
                if (!Intrinsics.areEqual(novelCollectStruct.getFromKnowledge(), ProfileManager.VERSION)) {
                    return;
                }
                LLLLZLL(false, c2224808gt, novelCollectStruct);
                c2224808gt.g.setText(novelCollectStruct.getBookShelfInVisibleWord());
            }
        }
    }

    public final void LLLLZLLIL(View itemView, final int i, final NovelCollectStruct novelCollectStruct) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        INovelProfileService iNovelProfileServiceLJ = NovelProfileService.LJ();
        if (iNovelProfileServiceLJ != null && iNovelProfileServiceLJ.LIZIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.08T1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08T1.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08T1 c08t1, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c08t1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ada.NovelCollectAdapter$setItemOnLongClick$1", "com_ss_android_ugc_aweme_favorites_adapter_NovelCollectAdapter$setItemOnLongClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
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
        }
    }

    public final void LLLLZLL(boolean z, C2224808gt c2224808gt, NovelCollectStruct novelCollectStruct) {
        String string;
        c2224808gt.itemView.setClickable(z);
        c2224808gt.e.setEnabled(z);
        if (z) {
            c2224808gt.d.setVisibility(0);
            c2224808gt.g.setVisibility(8);
            c2224808gt.f.setVisibility(8);
            c2224808gt.h.setBackgroundResource(this.z);
            DuxButton duxButton = c2224808gt.e;
            Intrinsics.checkNotNullParameter(novelCollectStruct, "<this>");
            Integer bookShelfType = novelCollectStruct.getBookShelfType();
            if (bookShelfType != null && bookShelfType.intValue() == 1) {
                string = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f111599);
            } else {
                string = ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11159f);
            }
            duxButton.setText(string);
            return;
        }
        c2224808gt.d.setVisibility(8);
        c2224808gt.g.setVisibility(0);
        c2224808gt.f.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2224808gt.itemView, null);
        c2224808gt.h.setBackground(null);
        c2224808gt.e.setText(ResUtilKt.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1115a9));
    }

    public final void LLLLZIL(NovelCollectStruct novelCollectStruct, String str, int i) {
        String bookId;
        String bookId2;
        String name;
        String author;
        String bookId3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_novel", ProfileManager.VERSION);
        String str2 = "";
        if (novelCollectStruct == null || (bookId = novelCollectStruct.getBookId()) == null) {
            bookId = "";
        }
        eventMapBuilderNewBuilder.appendParam("novel_id", bookId);
        if (novelCollectStruct == null || (bookId2 = novelCollectStruct.getBookId()) == null) {
            bookId2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("book_id", bookId2);
        if (novelCollectStruct == null || (name = novelCollectStruct.getName()) == null) {
            name = "";
        }
        eventMapBuilderNewBuilder.appendParam("book_name", name);
        eventMapBuilderNewBuilder.appendParam("channel_id", "");
        eventMapBuilderNewBuilder.appendParam("log_id", "");
        eventMapBuilderNewBuilder.appendParam("rank", i);
        if (Intrinsics.areEqual(str, "show_book")) {
            eventMapBuilderNewBuilder.appendParam("duration", "");
        }
        if (novelCollectStruct != null && Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) novelCollectStruct.getGene()).toString(), "902")) {
            String str3 = this.x;
            String bookId4 = novelCollectStruct.getBookId();
            if (bookId4 == null) {
                bookId4 = "";
            }
            eventMapBuilderNewBuilder.appendParam(str3, bookId4);
        }
        eventMapBuilderNewBuilder.appendParam("module_name", "mine_tab_collect");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.adapter.NovelCollectAdapter", "com.ss.android.ugc.aweme.favorites.adapter.NovelCollectAdapter", "bookEventSet", "(Lcom/ss/android/ugc/aweme/profile/model/NovelCollectStruct;Ljava/lang/String;I)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "collection_bookshelf");
        eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_CONTENT, "book");
        if (novelCollectStruct == null || (author = novelCollectStruct.getAuthor()) == null) {
            author = "";
        }
        eventMapBuilderNewBuilder2.appendParam("author_id", author);
        if (novelCollectStruct != null && (bookId3 = novelCollectStruct.getBookId()) != null) {
            str2 = bookId3;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.favorites.adapter.NovelCollectAdapter", "com.ss.android.ugc.aweme.favorites.adapter.NovelCollectAdapter", "bookEventSet", "(Lcom/ss/android/ugc/aweme/profile/model/NovelCollectStruct;Ljava/lang/String;I)V", "0");
    }
}
