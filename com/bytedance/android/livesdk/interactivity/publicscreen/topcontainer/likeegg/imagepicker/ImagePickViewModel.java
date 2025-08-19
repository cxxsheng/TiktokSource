package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker;

import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS763S0100000_12;
import android.content.ContentResolver;
import android.database.Cursor;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;

/* loaded from: classes5.dex */
public final class ImagePickViewModel extends ViewModel {
    public ArrayList<String> b;
    public int c;
    public ContentResolver d;
    public final MutableLiveData<ArrayList<String>> a = new MutableLiveData<>();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(4));

    public static int Yk1(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_data");
        }
        Object[] objArr = {"_data"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_data");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1609161819);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_data");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final void Zk1(boolean z) {
        if (z) {
            this.c++;
        } else {
            this.c = 0;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS763S0100000_12(this, 3));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableCreate.compose(new C945080aal()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(this, 39), 5), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(42), 5)), (CompositeDisposable) this.e.getValue());
    }
}
