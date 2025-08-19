package X;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596190rWw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final RenderPiece LJFF(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        RenderPiece renderPiece = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
        renderPiece.setType(PieceType.STRING.getPieceType());
        renderPiece.setText(content);
        renderPiece.setStringValue(content);
        return renderPiece;
    }

    @JvmStatic
    public static final RenderPiece LIZ(int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        BitmapFactory.decodeResource(C1621630sBy.LJIJI(), i, options);
        RenderPiece renderPiece = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
        renderPiece.setType(PieceType.IMAGE.getPieceType());
        renderPiece.setText("");
        ITextPieceImage iTextPieceImage = (ITextPieceImage) ((FlexModel) C21248617yr.LIZLLL(ITextPieceImage.class));
        iTextPieceImage.setResourceType(ITextPieceImage.ResourceType.Local);
        iTextPieceImage.setLocalResId(i);
        iTextPieceImage.setWidth(options.outWidth);
        iTextPieceImage.setHeight(options.outHeight);
        renderPiece.setImageValue(iTextPieceImage);
        return renderPiece;
    }

    @JvmStatic
    public static final RenderPiece LJ(int i, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String str = String.format("#%08X", Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return LJI(content, str);
    }

    @JvmStatic
    public static final RenderPiece LJI(String content, String contentColor) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentColor, "contentColor");
        RenderPiece renderPiece = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
        renderPiece.setType(PieceType.STRING.getPieceType());
        renderPiece.setText(content);
        renderPiece.setStringValue(content);
        ITextFormat iTextFormat = (ITextFormat) ((FlexModel) C21248617yr.LIZLLL(ITextFormat.class));
        iTextFormat.setColor(contentColor);
        iTextFormat.setUseRemoteColor(true);
        renderPiece.setFormat(iTextFormat);
        return renderPiece;
    }

    @JvmStatic
    public static final RenderPiece LIZIZ(IImageModel model, ITextPieceImage.ScaleType scaleType, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (model.getWidth() != 0 && model.getHeight() != 0) {
            RenderPiece renderPieceLIZJ = LIZJ("我的", model, (int) (C1587880rJX.LIZ() * model.getWidth()), (int) (C1587880rJX.LIZ() * model.getHeight()));
            ITextPieceImage imageValue = renderPieceLIZJ.getImageValue();
            if (imageValue != null) {
                imageValue.setScaleType(scaleType);
            }
            renderPieceLIZJ.setImageDefaultRes(num);
            return renderPieceLIZJ;
        }
        RenderPiece renderPieceLIZLLL = LIZLLL("我的", model, C1587880rJX.LIZ() / 3.0f);
        ITextPieceImage imageValue2 = renderPieceLIZLLL.getImageValue();
        if (imageValue2 != null) {
            imageValue2.setScaleType(scaleType);
        }
        renderPieceLIZLLL.setImageDefaultRes(num);
        return renderPieceLIZLLL;
    }

    public static RenderPiece LIZLLL(String placeholder, IImageModel model, float f) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(model, "model");
        RenderPiece renderPiece = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
        renderPiece.setType(PieceType.IMAGE.getPieceType());
        renderPiece.setText(placeholder);
        ITextPieceImage iTextPieceImage = (ITextPieceImage) ((FlexModel) C21248617yr.LIZLLL(ITextPieceImage.class));
        iTextPieceImage.setEnableTextWhenFailed(false);
        iTextPieceImage.setResourceType(ITextPieceImage.ResourceType.NetWork);
        iTextPieceImage.setImageModel(model);
        iTextPieceImage.setScaleX(f);
        iTextPieceImage.setScaleY(f);
        renderPiece.setImageValue(iTextPieceImage);
        return renderPiece;
    }

    @JvmStatic
    public static final RenderPiece LIZJ(String placeholder, IImageModel model, int i, int i2) {
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(model, "model");
        RenderPiece renderPiece = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
        renderPiece.setType(PieceType.IMAGE.getPieceType());
        renderPiece.setText(placeholder);
        ITextPieceImage iTextPieceImage = (ITextPieceImage) ((FlexModel) C21248617yr.LIZLLL(ITextPieceImage.class));
        iTextPieceImage.setResourceType(ITextPieceImage.ResourceType.NetWork);
        iTextPieceImage.setImageModel(model);
        iTextPieceImage.setWidth(i);
        iTextPieceImage.setHeight(i2);
        renderPiece.setImageValue(iTextPieceImage);
        return renderPiece;
    }

    @JvmStatic
    public static final RenderPiece LJII(IBaseUser iBaseUser, String str, boolean z, boolean z2) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str = C1587960rJf.LIZ(iBaseUser, z2);
        }
        if (z) {
            str2 = "：";
        } else {
            str2 = "";
        }
        RenderPiece renderPiece = new RenderPiece((ITextPiece) ((FlexModel) C21248617yr.LIZLLL(ITextPiece.class)));
        renderPiece.setType(PieceType.USER.getPieceType());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        renderPiece.setText(StringBuilderCache.release(sb));
        ITextPieceUser iTextPieceUser = (ITextPieceUser) ((FlexModel) C21248617yr.LIZLLL(ITextPieceUser.class));
        iTextPieceUser.setUser(iBaseUser);
        iTextPieceUser.setWithColon(true);
        renderPiece.setUserValue(iTextPieceUser);
        return renderPiece;
    }
}
