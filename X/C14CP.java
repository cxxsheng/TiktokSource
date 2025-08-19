package X;

import Y.ACListenerS45S0200000_33;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.FeedArrayList;
import com.ss.android.ugc.aweme.feed.double_column.experiment.DoubleColumnStyleExperiment;
import com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.14CP, reason: invalid class name */
/* loaded from: classes36.dex */
public class C14CP extends C14CV<C14CQ> {
    public final List<Aweme> b;
    public final C1219250hiy c;
    public final int d;
    public final LinkedList<Aweme> e;
    public final IAdSupportService f;
    public C1679840thr g;

    public static float LLLLIL(int i, int i2) {
        float f = i2 / i;
        float f2 = 0.75f;
        if (f >= 0.75f) {
            f2 = 1.3333334f;
            if (f <= 1.3333334f) {
                return f;
            }
        }
        return f2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Aweme> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Object orNull;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        List<Aweme> list = this.b;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, holder.getLayoutPosition());
        } else {
            orNull = null;
        }
        this.e.remove(orNull);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Aweme aweme;
        List<Aweme> list = this.b;
        if (list != null) {
            aweme = list.get(i);
        } else {
            aweme = null;
        }
        if (aweme != null) {
            if (aweme.isLive()) {
                if (!aweme.isAd()) {
                    return 1;
                }
                return 4;
            }
            if (aweme.isAd()) {
                return 3;
            }
            if (aweme.getAwemeType() == 68) {
                return 2;
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C14CV, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        DoubleColumnFragment doubleColumnFragment;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        List<Aweme> list = this.b;
        Aweme aweme = null;
        if (list != null) {
            aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, holder.getLayoutPosition());
        }
        this.e.add(aweme);
        Fragment fragment = this.c.LIZIZ;
        if ((fragment instanceof DoubleColumnFragment) && (doubleColumnFragment = (DoubleColumnFragment) fragment) != null && !doubleColumnFragment.p) {
            return;
        }
        LLLLLIL(aweme);
    }

    public final void LLLLL(Aweme aweme) {
        String aid;
        String authorUid;
        Integer numValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.c.LIZLLL);
        String desc = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        eventMapBuilderNewBuilder.appendParam("debug", desc);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("global_client_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.double_column.adapter.BaseDoubleColumnAdapter", "com.ss.android.ugc.aweme.feed.double_column.adapter.BaseDoubleColumnAdapter", "mobClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public final void LLLLLJIL(List<? extends Aweme> list) {
        Integer numValueOf;
        Aweme aweme;
        int iIntValue;
        int size;
        int iIntValue2;
        Aweme aweme2;
        List<Aweme> list2 = this.b;
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        } else {
            numValueOf = null;
        }
        List<Aweme> list3 = this.b;
        int size2 = 0;
        if (list3 != null) {
            aweme = list3.get(0);
        } else {
            aweme = null;
        }
        List<Aweme> list4 = this.b;
        if (list4 != null) {
            list4.clear();
            ArrayList arrayList = (ArrayList) list;
            list4.addAll(arrayList.subList(CollectionsKt___CollectionsKt.indexOf(list, aweme), arrayList.size()));
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        List<Aweme> list5 = this.b;
        if (list5 != null) {
            size = list5.size();
        } else {
            size = ((ArrayList) list).size();
        }
        notifyItemRangeInserted(iIntValue, size);
        List<Aweme> list6 = this.b;
        if (list6 != null) {
            size2 = list6.size();
        }
        if (numValueOf != null) {
            iIntValue2 = numValueOf.intValue();
        } else {
            iIntValue2 = size2;
        }
        while (iIntValue2 < size2) {
            List<Aweme> list7 = this.b;
            if (list7 != null) {
                aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list7, iIntValue2);
            } else {
                aweme2 = null;
            }
            C931400aEh.LIZIZ(aweme2);
            iIntValue2++;
        }
    }

    public final void LLLLJI(Aweme aweme) {
        if (aweme != null && aweme.isAd()) {
            if (aweme.isLive()) {
                C1679860tht.LJI = true;
                this.f.LJIILLIIL(UGFileUtilsKt.getContext(), aweme, 0L, "click", "double");
                return;
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "otherclick", "umeng");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("draw_ad_type", "double");
            String aid = aweme.getAid();
            if (aid != null) {
                for (Map.Entry entry : ((LinkedHashMap) C21403418ij.LIZ(aid)).entrySet()) {
                    jsonObject.addProperty((String) entry.getKey(), entry.getValue().toString());
                }
            }
            c19818112ZcLJ.LIZLLL(FormatExtensionKtKt.toJSONString(jsonObject), "ad_extra_data");
            c19818112ZcLJ.LIZLLL("double", "refer");
            c19818112ZcLJ.LJIIIZ();
            C1679860tht.LJFF = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0150 A[PHI: r2
      0x0150: PHI (r2v3 com.ss.android.ugc.aweme.base.model.UrlModel) = (r2v2 com.ss.android.ugc.aweme.base.model.UrlModel), (r2v7 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:80:0x014d, B:73:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0154 A[PHI: r1 r2
      0x0154: PHI (r1v11 java.lang.Long) = (r1v10 java.lang.Long), (r1v13 java.lang.Long) binds: [B:83:0x0151, B:76:0x0141] A[DONT_GENERATE, DONT_INLINE]
      0x0154: PHI (r2v4 com.ss.android.ugc.aweme.base.model.UrlModel) = (r2v3 com.ss.android.ugc.aweme.base.model.UrlModel), (r2v6 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:83:0x0151, B:76:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLIL(com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14CP.LLLLLIL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public C14CP(FeedArrayList feedArrayList, C1219250hiy mDcContext) {
        Intrinsics.checkNotNullParameter(mDcContext, "mDcContext");
        this.b = feedArrayList;
        this.c = mDcContext;
        this.d = (UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) - C23573095k.LIZLLL(24)) / 2;
        this.e = new LinkedList<>();
        this.f = LiveAdSupportService.LJIJ();
    }

    public final void LLLLLILLIL(Aweme aweme, C14CT c14ct) {
        IRoom liveRoom;
        ImageModel cover;
        IRoom liveRoom2;
        String previewIntro;
        String uri;
        long j;
        RoomFeedCellStruct roomFeedCellStruct;
        LiveRoomStruct liveRoomStruct;
        Room room;
        PreviewExposeData previewExposeData;
        Room room2;
        List<String> urls = null;
        if (aweme != null) {
            liveRoom = aweme.getLiveRoom();
        } else {
            liveRoom = null;
        }
        if ((liveRoom instanceof Room) && (room2 = (Room) liveRoom) != null) {
            cover = room2.getCover();
        } else {
            cover = null;
        }
        if (aweme != null) {
            liveRoom2 = aweme.getLiveRoom();
        } else {
            liveRoom2 = null;
        }
        if ((liveRoom2 instanceof Room) && (room = (Room) liveRoom2) != null && (previewExposeData = room.exposeData) != null) {
            previewIntro = previewExposeData.getPreviewIntro();
        } else {
            previewIntro = null;
        }
        DuxTextView duxTextView = c14ct.b;
        if (duxTextView != null) {
            duxTextView.setText(previewIntro);
        }
        if (cover != null) {
            uri = cover.getUri();
            urls = cover.getUrls();
        } else {
            uri = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, urls));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.into(c14ct.a);
        lightenImageRequestBuilderLoad.display();
        DuxImageView duxImageView = c14ct.h;
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f0813b2);
            C1044620dBJ.LJJJLL(duxImageView, C23573095k.LIZLLL(20));
            C1044620dBJ.LJJJZ(duxImageView, C23573095k.LIZLLL(44));
        }
        DuxImageView duxImageView2 = c14ct.i;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(0);
        }
        DuxImageView duxImageView3 = c14ct.f;
        if (duxImageView3 != null) {
            duxImageView3.setImageResource(R.drawable.__res_0x7f0813b3);
        }
        DuxTextView duxTextView2 = c14ct.e;
        if (duxTextView2 != null) {
            C1077650e2a c1077650e2a = C1077650e2a.LIZ;
            if (aweme != null && (roomFeedCellStruct = aweme.getRoomFeedCellStruct()) != null && (liveRoomStruct = roomFeedCellStruct.room) != null) {
                j = liveRoomStruct.user_count;
            } else {
                j = -1;
            }
            duxTextView2.setText(StringsKt__StringsJVMKt.replace$default(C1077650e2a.LIZIZ(c1077650e2a, j, "", false, false, false, 24), "w", "万", false, 4, (Object) null));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c14ct.g, new ACListenerS45S0200000_33(this, aweme, 27));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (((Boolean) DoubleColumnStyleExperiment.LIZIZ.getValue()).booleanValue()) {
            i2 = R.layout.__res_0x7f0d0852;
        } else {
            i2 = R.layout.__res_0x7f0d084d;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C14CQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup5 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0851, viewGroup5, true);
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        C1679840thr c1679840thr = new C1679840thr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        this.g = c1679840thr;
                        return c1679840thr;
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0850, viewGroup4, true);
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C14CS(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d084f, viewGroup3, true);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C14CR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d084e, viewGroup2, true);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C14CU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d084e, viewGroup, true);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C14CT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0249 A[PHI: r7
      0x0249: PHI (r7v17 int) = (r7v16 int), (r7v23 int) binds: [B:138:0x0245, B:105:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0349 A[PHI: r7
      0x0349: PHI (r7v5 java.lang.String) = (r7v4 java.lang.String), (r7v25 java.lang.String), (r7v25 java.lang.String) binds: [B:189:0x0345, B:59:0x00ee, B:61:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0354 A[PHI: r2
      0x0354: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v30 java.lang.String), (r2v30 java.lang.String) binds: [B:194:0x0350, B:35:0x008f, B:37:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017c  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, int r21) {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14CP.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
