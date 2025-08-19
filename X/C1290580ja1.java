package X;

import O.O;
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
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0ja1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290580ja1 implements Converter<TypedInput, FeedItemList> {
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(true);
    public static final String LJ = "idl_wire_convert";
    public final Gson LIZ;
    public final C1290200jZP<FeedItemList> LIZIZ;
    public final Type LIZJ;

    @Override // com.bytedance.retrofit2.Converter
    public final FeedItemList convert(TypedInput typedInput) throws IOException {
        boolean z;
        TypedInput typedInput2 = typedInput;
        String strMimeType = typedInput2.mimeType();
        if (!TextUtils.isEmpty(strMimeType) && strMimeType.contains("json")) {
            z = true;
        } else {
            z = false;
        }
        AtomicBoolean atomicBoolean = LIZLLL;
        if (atomicBoolean.get()) {
            atomicBoolean.getAndSet(false);
            Observable.just("").observeOn(Schedulers.io()).subscribe(new AConsumerS6S0010000_27(z, 2));
        }
        if (z) {
            CrashlyticsWrapper.log("IDL_PbAndJson", "response json");
            String charset = "UTF-8";
            if (typedInput2.mimeType() != null) {
                charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
            }
            InputStreamReader inputStreamReader = new InputStreamReader(typedInput2.in(), charset);
            try {
                FeedItemList feedItemList = (FeedItemList) this.LIZ.getAdapter(TypeToken.get(this.LIZJ)).com_squareup_wire_ByteStringTypeAdapter__read$___twin___(this.LIZ.newJsonReader(inputStreamReader));
                try {
                    inputStreamReader.close();
                    return feedItemList;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.pro2.com50", "jcom9ty", "java/io/IOException", ProfileManager.VERSION);
                    return feedItemList;
                }
            } catch (Throwable th) {
                try {
                    inputStreamReader.close();
                    throw th;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.api.pro2.com50", "jcom9ty", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
        }
        try {
            FeedItemList feedItemListConvert = this.LIZIZ.convert(typedInput2);
            C1290590ja2.LIZIZ.LIZ(feedItemListConvert);
            return feedItemListConvert;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.api.pro2.com50", "con1", "java/lang/Throwable", ProfileManager.VERSION);
            C1290590ja2.LIZIZ.LIZIZ(th2);
            throw th2;
        }
    }

    public C1290580ja1(Gson gson, Type type) {
        this.LIZ = gson;
        Class cls = (Class) type;
        try {
            this.LIZIZ = new C1290200jZP<>((ProtoAdapter) cls.getField("ADAPTER").get(null));
            this.LIZJ = type;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.pro2.com50", "g", "java/lang/Exception", ProfileManager.VERSION);
            throw new IllegalArgumentException(O.C("failed to access ", cls.getName(), "#ADAPTER"), e);
        }
    }
}
