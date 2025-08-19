package X;

import Y.ACallableS2S1100000_6;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564510qhq implements InterfaceC937930aPE {
    public static boolean LIZ;
    public static final PublishSubject<Boolean> LIZIZ;
    public static final PublishSubject<Boolean> LIZJ;

    static {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create<Boolean>()");
        LIZIZ = publishSubjectCreate;
        PublishSubject<Boolean> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create<Boolean>()");
        LIZJ = publishSubjectCreate2;
    }

    @Override // X.InterfaceC937930aPE
    public final void LJJJJLL(Context context, String json) {
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(json, "json");
        if (!LIZ && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "annie_setting_sp", 0)) != null) {
            Observable.fromCallable(new ACallableS2S1100000_6(sharedPreferences, json, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) new Consumer() { // from class: X.0qhp
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    Boolean bool = (Boolean) obj;
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            C1564510qhq.LIZ = true;
                        }
                        C1564510qhq.LIZIZ.onNext(bool);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC937930aPE
    public final void LLIIIL(Context context, final JsonObject settings) {
        final SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (!LIZ && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "annie_setting_sp", 0)) != null) {
            Observable.fromCallable(new Callable() { // from class: X.0AsX
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putString("annie_setting_from_server_key", settings.toString());
                    return Boolean.valueOf(editorEdit.commit());
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) C1564520qhr.a);
        }
    }
}
