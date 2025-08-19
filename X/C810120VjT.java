package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.BaseApiResponse;

/* renamed from: X.0VjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810120VjT extends BaseApiResponse {
    @Override // com.bytedance.sdk.account.api.call.BaseApiResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdTokenResponse{platformName='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", platformAppId=");
        sb.append(0);
        sb.append(", accessToken='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", expiresIn=");
        sb.append(0L);
        sb.append(", openId='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", refreshToken='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", refreshExpiresIn=");
        sb.append(0L);
        sb.append(", scopes='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", refreshTime=");
        sb.append(0L);
        sb.append(", captcha='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", descUrl='");
        sb.append((String) null);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
