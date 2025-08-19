package X;

import android.text.TextUtils;
import com.bytedance.android.ec.adapter.api.model.network.multipart.DigestUtil;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.util.Map;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* renamed from: X.12ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19886112ka implements InterfaceC19884712kM<C0E48> {
    public final /* synthetic */ File LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Observer LIZJ;

    @Override // X.InterfaceC19884712kM
    public final C21386718g2<C0E48> execute() {
        String absolutePath;
        File file = this.LIZ;
        if (file != null && file.exists()) {
            TransmitHandler transmitHandler = C0OP7.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            StringBuilder sb = StringBuilderCache.get();
            String str = C0OY9.LIZ;
            sb.append(str);
            sb.append("data");
            sb.append(this.LIZ.getName());
            sb.append("ts");
            sb.append(jCurrentTimeMillis);
            sb.append(str);
            String strMd5Hex = DigestUtil.md5Hex(StringBuilderCache.release(sb).getBytes());
            FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
            filterNullArrayList.add(C19884912kO.LIZ("ts", String.valueOf(jCurrentTimeMillis)));
            filterNullArrayList.add(C19884912kO.LIZ("sign", strMd5Hex));
            Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
            String url = this.LIZIZ;
            File file2 = this.LIZ;
            C0OYE.LIZ(url, filterNullArrayList);
            Intrinsics.checkNotNullParameter(url, "url");
            if (!TextUtils.isEmpty("data") && file2 != null) {
                ECApiData eCApiData = (ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C19884012kF.LIZ(url, filterNullArrayList, true, MultipartBody.Part.createFormData("data", file2.getName(), RequestBody.create(MediaType.parse("multipart/form-data"), file2))), C0E48.class);
                Observer observer = this.LIZJ;
                if (observer != null) {
                    observer.update(null, null);
                }
                return C0OY9.LIZJ(eCApiData, mapLIZ, null);
            }
            throw new IllegalArgumentException("file key or file object is null !!!!");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("screenshot file don't exists in path ");
        File file3 = this.LIZ;
        if (file3 == null) {
            absolutePath = "empty file path。";
        } else {
            absolutePath = file3.getAbsolutePath();
        }
        sb2.append(absolutePath);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public C19886112ka(File file, String str, C19886212kb c19886212kb) {
        this.LIZ = file;
        this.LIZIZ = str;
        this.LIZJ = c19886212kb;
    }
}
