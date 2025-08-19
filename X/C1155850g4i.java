package X;

import com.bytedance.ug.sdk.luckycat.container.url_replace.ILuckyCatUrlReplaceService;

/* renamed from: X.0g4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155850g4i extends AbstractC1152860fzt<ILuckyCatUrlReplaceService> implements ILuckyCatUrlReplaceService {
    public static final C1155850g4i b = new C1155850g4i();

    @Override // X.AbstractC1152860fzt
    public final String LJ() {
        return "com.bytedance.ug.sdk.luckycat.url_replace.LuckyCatUrlReplaceServiceImpl";
    }

    @Override // com.bytedance.ug.sdk.luckycat.container.url_replace.ILuckyCatUrlReplaceService
    public final String replaceUrl(String str, boolean z) {
        String strReplaceUrl;
        ILuckyCatUrlReplaceService iLuckyCatUrlReplaceServiceLIZ = LIZ();
        if (iLuckyCatUrlReplaceServiceLIZ != null && (strReplaceUrl = iLuckyCatUrlReplaceServiceLIZ.replaceUrl(str, z)) != null) {
            return strReplaceUrl;
        }
        return str;
    }
}
