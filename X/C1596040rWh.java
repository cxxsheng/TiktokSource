package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.live.richcontent.model.style.ImageStyle;

/* renamed from: X.0rWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596040rWh {
    public static final int LIZ = C1621630sBy.LIZJ(20.0f);

    public static ImageStyle LIZ(float f) {
        return new ImageStyle(ImageStyle.AdjustType.SCALE, 0, 0, f, (int) (LIZ * f), 0, null, null, null, 0, 0, null, 0, 0, 0, 2097126);
    }

    public static C1587950rJe LIZIZ(RenderPiece renderPiece, InterfaceC1581150r8g interfaceC1581150r8g) {
        final IBaseUser user;
        final SchemaInfo convertedSchema = renderPiece.getConvertedSchema();
        if (convertedSchema != null && !TextUtils.isEmpty(convertedSchema.getSchemaUrl())) {
            return new C1587950rJe(new InterfaceC1586860rHt() { // from class: X.0rWk
                @Override // X.InterfaceC1586860rHt
                public final SchemaInfo LIZIZ() {
                    return convertedSchema;
                }
            });
        }
        if (interfaceC1581150r8g != null) {
            return new C1587950rJe(interfaceC1581150r8g);
        }
        ITextPieceUser userValue = renderPiece.getUserValue();
        if (userValue == null || (user = userValue.getUser()) == null || renderPiece.getType() != PieceType.USER.getPieceType()) {
            return null;
        }
        return new C1587950rJe(new InterfaceC1587600rJ5() { // from class: X.0rWl
            @Override // X.InterfaceC1587600rJ5
            public final IBaseUser getUser() {
                return user;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0290 A[PHI: r1
      0x0290: PHI (r1v33 X.039O) = (r1v36 X.039O), (r1v36 X.039O), (r1v36 X.039O), (r1v37 X.039O) binds: [B:22:0x0074, B:24:0x007a, B:26:0x0082, B:20:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1589190rLe LIZJ(X.C1586890rHw r34, float r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 1362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1596040rWh.LIZJ(X.0rHw, float, java.lang.String):X.0rLe");
    }
}
