package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;

/* renamed from: X.0rmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1605670rmE {
    Single<AbstractC1597450rYy<List<C1GEZ>>> LIZ(Context context, String str, IText iText, Map<String, ? extends ITextPiece> map, TextAlignType textAlignType, String str2, String str3, int i, boolean z, C1605710rmI c1605710rmI);

    Single<AbstractC1597450rYy<Bitmap>> LIZIZ(Context context, IText iText, Map<String, ? extends ITextPiece> map, int i, int i2, TextAlignType textAlignType);
}
