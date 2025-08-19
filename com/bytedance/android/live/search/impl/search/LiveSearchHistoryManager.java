package com.bytedance.android.live.search.impl.search;

import X.C0B6F;
import X.C1606010rmm;
import X.C280530AsK;
import Y.AConsumerS94S0100000_6;
import Y.AOSubscribeS759S0100000_6;
import android.content.SharedPreferences;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.search.impl.search.helper.LiveSearchSPHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveSearchHistoryManager {
    public static Disposable LIZIZ;
    public static final LiveSearchHistoryManager LIZ = new LiveSearchHistoryManager();
    public static String LIZJ = "0";
    public static List<C0B6F> LIZLLL = new ArrayList();

    public static List LIZ() {
        List<C0B6F> arrayList;
        String string;
        SharedPreferences.Editor editorPutString;
        String curUserId = C1606010rmm.LIZIZ.user().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (!Intrinsics.areEqual(LIZJ, curUserId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search_history");
            sb.append(curUserId);
            String key = StringBuilderCache.release(sb);
            if (!C280530AsK.LIZIZ(LIZJ)) {
                Lazy lazy = LiveSearchSPHelper.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("search_history");
                sb2.append(LIZJ);
                String key2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(key2, "key");
                ArrayList arrayList2 = new ArrayList();
                SharedPreferences.Editor editor = LiveSearchSPHelper.LIZIZ;
                if (editor != null && (editorPutString = editor.putString(key2, GsonProtectorUtils.toJson(GsonHelper.get(), arrayList2))) != null) {
                    editorPutString.commit();
                }
            }
            Lazy lazy2 = LiveSearchSPHelper.LIZ;
            Intrinsics.checkNotNullParameter(key, "key");
            try {
                Type type = new TypeToken<List<? extends C0B6F>>() { // from class: X.0BBi
                }.getType();
                SharedPreferences sharedPreferences = (SharedPreferences) LiveSearchSPHelper.LIZ.getValue();
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString(key, "");
                } else {
                    string = null;
                }
                arrayList = (List) GsonHelper.get().fromJson(string, type);
                Intrinsics.checkNotNull(arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.h.liv707", "gar", "java/lang/Exception", ProfileManager.VERSION);
                arrayList = new ArrayList<>();
            }
            LIZLLL = arrayList;
            LIZJ = curUserId;
        }
        return LIZLLL;
    }

    public static void LIZIZ(List list) {
        LIZLLL = list;
        LIZIZ = Observable.create(new AOSubscribeS759S0100000_6(list, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04Ye
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(187), 293));
    }
}
