package X;

import Y.AConsumerS6S0010000_27;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0ja3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290600ja3 implements Converter<TypedInput, C1290640ja7> {
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(true);
    public static final String LJ = "wire_convert";
    public final Gson LIZ;
    public final C1290620ja5 LIZIZ;
    public final Type LIZJ;

    @Override // com.bytedance.retrofit2.Converter
    public final C1290640ja7 convert(TypedInput typedInput) throws IOException {
        boolean z;
        int i;
        TypedInput typedInput2 = typedInput;
        Type type = this.LIZJ;
        boolean z2 = true;
        if (type != null && type == FeedItemList.class && typedInput2 != null) {
            String strMimeType = typedInput2.mimeType();
            if (!TextUtils.isEmpty(strMimeType) && strMimeType.contains("json")) {
                z = true;
            } else {
                z = false;
            }
            C1259950imc c1259950imc = C997103oM.LIZ;
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            if (c1259950imc.LJI == -1) {
                c1259950imc.LJI = i;
            }
        }
        String strMimeType2 = typedInput2.mimeType();
        if (TextUtils.isEmpty(strMimeType2) || !strMimeType2.contains("json")) {
            z2 = false;
        }
        AtomicBoolean atomicBoolean = LIZLLL;
        if (atomicBoolean.get()) {
            atomicBoolean.getAndSet(false);
            Observable.just("").observeOn(Schedulers.io()).subscribe(new AConsumerS6S0010000_27(z2, 0));
        }
        if (z2) {
            CrashlyticsWrapper.log("ComposePbAndJson", "response json");
            String charset = "UTF-8";
            if (typedInput2.mimeType() != null) {
                charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
            }
            InputStreamReader inputStreamReader = new InputStreamReader(typedInput2.in(), charset);
            try {
                C1290640ja7 c1290640ja7LIZ = C1290640ja7.LIZ(this.LIZ.getAdapter(TypeToken.get(this.LIZJ)).com_squareup_wire_ByteStringTypeAdapter__read$___twin___(this.LIZ.newJsonReader(inputStreamReader)));
                try {
                    inputStreamReader.close();
                    return c1290640ja7LIZ;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.pro2.com82", "jcom9ty", "java/io/IOException", ProfileManager.VERSION);
                    return c1290640ja7LIZ;
                }
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                    throw th;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.api.pro2.com82", "jcom9ty", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
        }
        return C1290640ja7.LIZIZ(this.LIZIZ.convert(typedInput2));
    }

    public C1290600ja3(ParameterizedType parameterizedType, Gson gson) {
        this.LIZ = gson;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        this.LIZIZ = new C1290620ja5(ProtoAdapter.get((Class) actualTypeArguments[0]));
        this.LIZJ = actualTypeArguments[1];
    }
}
