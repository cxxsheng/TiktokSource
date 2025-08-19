package com.bytedance.android.gamecp.business.comment.edit;

import X.C12CK;
import X.C1904840zYl;
import X.C19616011i7;
import X.C828200WUd;
import Y.AConsumerS126S0100000_39;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.gamecp.business.api.edit.GameCommentEditApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class CommentEditViewModel extends ViewModel {
    public final /* synthetic */ C1904840zYl a = new C1904840zYl();
    public final MutableLiveData<C19616011i7> b = new MutableLiveData<>();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(2));
    public final MutableLiveData<ArrayList<C828200WUd>> d;
    public final Lazy e;
    public Integer f;
    public boolean g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadingStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadingStatus[] $VALUES;
        public static final LoadingStatus ERROR;
        public static final LoadingStatus LOADING;
        public static final LoadingStatus SUCCESS;

        public static EnumEntries<LoadingStatus> getEntries() {
            return $ENTRIES;
        }

        public static LoadingStatus[] values() {
            return (LoadingStatus[]) $VALUES.clone();
        }

        static {
            LoadingStatus loadingStatus = new LoadingStatus("LOADING", 0);
            LOADING = loadingStatus;
            LoadingStatus loadingStatus2 = new LoadingStatus("ERROR", 1);
            ERROR = loadingStatus2;
            LoadingStatus loadingStatus3 = new LoadingStatus("SUCCESS", 2);
            SUCCESS = loadingStatus3;
            LoadingStatus[] loadingStatusArr = {loadingStatus, loadingStatus2, loadingStatus3};
            $VALUES = loadingStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadingStatusArr);
        }

        public static LoadingStatus valueOf(String str) {
            return (LoadingStatus) Enum.valueOf(LoadingStatus.class, str);
        }

        public LoadingStatus(String str, int i) {
        }
    }

    public final MutableLiveData<LoadingStatus> Yk1() {
        return (MutableLiveData) this.e.getValue();
    }

    public final ArrayList<C828200WUd> Zk1() {
        return this.d.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() throws IllegalAccessException, JSONException, NoSuchMethodException, Resources.NotFoundException, InstantiationException, SecurityException {
        new ALambdaS870S0100000_39(this, 25).invoke();
        MutableLiveData<ArrayList<C828200WUd>> mutableLiveData = this.d;
        mutableLiveData.postValue(mutableLiveData.getValue());
        this.a.LIZIZ();
        super.onCleared();
    }

    public CommentEditViewModel() {
        MutableLiveData<ArrayList<C828200WUd>> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.postValue(new ArrayList<>());
        this.d = mutableLiveData;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(22));
        this.g = true;
        this.h = "";
        this.i = "";
    }

    public final void al1(C19616011i7 c19616011i7) {
        if (c19616011i7 != null) {
            if (StringsKt__StringsKt.isBlank(this.h)) {
                this.h = c19616011i7.LIZ;
            }
            this.b.postValue(c19616011i7);
            Yk1().postValue(LoadingStatus.SUCCESS);
            return;
        }
        if (this.k) {
            return;
        }
        this.k = true;
        Yk1().postValue(LoadingStatus.LOADING);
        Disposable disposableSubscribe = ((GameCommentEditApi) C12CK.LIZ().LIZIZ(GameCommentEditApi.class)).getCommentEditLimit(this.h).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 23), 10), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 24), 10));
        if (disposableSubscribe != null) {
            this.a.LIZ(disposableSubscribe);
        }
    }
}
