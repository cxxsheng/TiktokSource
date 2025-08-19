package X;

import Y.AConsumerS90S0100000_2;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.api.PoiCommentApi;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentCommitResponse;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentData;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentGetResponse;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05mK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1494105mK extends ViewModel {
    public static final ForegroundColorSpan i = new ForegroundColorSpan(ResUtilKt.getColor(R.color.TextReverse3));
    public static final ForegroundColorSpan j = new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f060156));
    public static final ForegroundColorSpan k = new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f060156));
    public final PoiCommentApi a;
    public final MutableLiveData<PoiCommentGetResponse> b;
    public final MutableLiveData<PoiCommentCommitResponse> c;
    public final List<Disposable> d;
    public final SpannableStringBuilder e;
    public boolean f;
    public boolean g;
    public PoiCommentData h;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        for (Disposable disposable : this.d) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
    }

    public C1494105mK() {
        PoiCommentApi.LIZ.getClass();
        this.a = C1494205mL.LIZ();
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new ArrayList();
        this.e = new SpannableStringBuilder();
    }

    public final SpannableStringBuilder cl1(int i2) {
        this.e.clear();
        if (i2 <= 0) {
            this.e.append(ResUtilKt.getString(R.string.__res_0x7f1168e2), i, 0);
            this.e.append(ResUtilKt.getString(R.string.__res_0x7f1168e8), j, 0);
        } else if (i2 < 10) {
            SpannableStringBuilder spannableStringBuilder = this.e;
            String string = ResUtilKt.getString(R.string.__res_0x7f1168e3);
            ForegroundColorSpan foregroundColorSpan = i;
            spannableStringBuilder.append(string, foregroundColorSpan, 0);
            this.e.append(String.valueOf(10 - i2), j, 0);
            this.e.append(ResUtilKt.getString(R.string.__res_0x7f1168e4), foregroundColorSpan, 0);
            this.e.append(ResUtilKt.getString(R.string.__res_0x7f1168e8), k, 0);
        } else if (10 <= i2) {
            if (i2 < 500) {
                this.e.append(ResUtilKt.format(R.string.__res_0x7f1168e5, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i2))), i, 0);
            } else {
                SpannableStringBuilder spannableStringBuilder2 = this.e;
                String string2 = ResUtilKt.getString(R.string.__res_0x7f1168e6);
                ForegroundColorSpan foregroundColorSpan2 = i;
                spannableStringBuilder2.append(string2, foregroundColorSpan2, 0);
                this.e.append(String.valueOf(i2), j, 0);
                this.e.append(ResUtilKt.getString(R.string.__res_0x7f1168e7), foregroundColorSpan2, 0);
            }
        }
        return this.e;
    }

    public final void Yk1(String eventName, HashMap<String, Object> map) {
        String enterFrom;
        String poiId;
        String poiBackendType;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiCommentData poiCommentData = this.h;
        Integer numValueOf = null;
        if (poiCommentData != null) {
            enterFrom = poiCommentData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        PoiCommentData poiCommentData2 = this.h;
        if (poiCommentData2 != null) {
            poiId = poiCommentData2.getPoiId();
        } else {
            poiId = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        PoiCommentData poiCommentData3 = this.h;
        if (poiCommentData3 != null) {
            poiBackendType = poiCommentData3.getPoiBackendType();
        } else {
            poiBackendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
        PoiCommentData poiCommentData4 = this.h;
        if (poiCommentData4 != null) {
            numValueOf = Integer.valueOf(poiCommentData4.getHasReward());
        }
        eventMapBuilderNewBuilder.appendParam("has_reward", numValueOf);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", 0);
        if (map != null) {
            for (String str : map.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                eventMapBuilderNewBuilder.appendParam(str2, map.get(str2));
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(eventName, mapBuilder);
    }

    public final void Zk1(String eventName, String str) {
        String enterFrom;
        String poiId;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiCommentData poiCommentData = this.h;
        String poiBackendType = null;
        if (poiCommentData != null) {
            enterFrom = poiCommentData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", 0);
        PoiCommentData poiCommentData2 = this.h;
        if (poiCommentData2 != null) {
            poiId = poiCommentData2.getPoiId();
        } else {
            poiId = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        PoiCommentData poiCommentData3 = this.h;
        if (poiCommentData3 != null) {
            poiBackendType = poiCommentData3.getPoiBackendType();
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiBackendType);
        if (str != null && str.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("subtitle_name", str);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(eventName, mapBuilder);
    }

    public final void al1(Integer num, String str, String str2) {
        Disposable disposableSubscribe = this.a.getCommentUrl(str, num, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 325), 97), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 326), 97));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((ArrayList) this.d).add(disposableSubscribe);
    }

    public final void bl1(String str, List<Long> list, PoiCommentData poiCommentData, Integer num, HashSet<String> hashSet) {
        String string;
        boolean z;
        String str2;
        boolean z2;
        String str3;
        int length;
        int size;
        Intrinsics.checkNotNullParameter(poiCommentData, "poiCommentData");
        if (list == null) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                sb.append(jLongValue);
                if (((Number) CollectionsKt___CollectionsKt.last((List) list)).longValue() != jLongValue) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        String poiId = poiCommentData.getPoiId();
        Integer sourceType = poiCommentData.getSourceType();
        String sourceId = poiCommentData.getSourceId();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Integer numValueOf = null;
        if (z) {
            str2 = null;
        } else {
            str2 = str;
        }
        int hasReward = poiCommentData.getHasReward();
        PrefetchManager.LIZ.evictAll();
        Disposable disposableSubscribe = this.a.submitCommentUrl(poiId, sourceType, sourceId, num, string, str2, hasReward).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 323), 97), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 324), 97));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((ArrayList) this.d).add(disposableSubscribe);
        StringBuilder sb2 = new StringBuilder();
        if (hashSet != null) {
            int size2 = hashSet.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (i2 == 0) {
                    sb2.append((String) CollectionsKt___CollectionsKt.elementAt(hashSet, i2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(',');
                    sb3.append((String) CollectionsKt___CollectionsKt.elementAt(hashSet, i2));
                    sb2.append(StringBuilderCache.release(sb3));
                }
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", poiCommentData.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("poi_id", poiCommentData.getPoiId());
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiCommentData.getPoiBackendType());
        String str4 = ProfileManager.VERSION;
        eventMapBuilderNewBuilder.appendParam("has_comment_attitude", ProfileManager.VERSION);
        if (list != null && (!list.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("has_comment_tag", str3);
        if (str == null || str.length() == 0) {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("has_comment_text", str4);
        eventMapBuilderNewBuilder.appendParam("has_comment_pic", "0");
        PoiCommentData poiCommentData2 = this.h;
        if (poiCommentData2 != null) {
            numValueOf = Integer.valueOf(poiCommentData2.getHasReward());
        }
        eventMapBuilderNewBuilder.appendParam("has_reward", numValueOf);
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        eventMapBuilderNewBuilder.appendParam("comment_text_length", length);
        eventMapBuilderNewBuilder.appendParam("picture_cnt", 0);
        if (hashSet != null) {
            size = hashSet.size();
        } else {
            size = 0;
        }
        eventMapBuilderNewBuilder.appendParam("subtitle_cnt", size);
        eventMapBuilderNewBuilder.appendParam("subtitle_name", sb2.toString());
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_comment_bar_finish", mapBuilder);
    }
}
