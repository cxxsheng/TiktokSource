package X;

import com.ss.android.ugc.aweme.notice.merge.BlockResponse;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050980dLZ {
    public static final /* synthetic */ int LIZ = 0;

    public static BlockResponse LIZ(BlockUserResponse blockUserResponse) {
        Intrinsics.checkNotNullParameter(blockUserResponse, "blockUserResponse");
        BlockResponse blockResponse = new BlockResponse();
        blockResponse.status_code = blockUserResponse.status_code;
        blockResponse.status_msg = blockUserResponse.status_msg;
        blockResponse.extra = blockUserResponse.extra;
        blockResponse.prompts = blockUserResponse.prompts;
        blockResponse.message = blockUserResponse.message;
        blockResponse.error_code = blockUserResponse.error_code;
        blockResponse.setBlockStatus(blockUserResponse.getBlockStatus());
        return blockResponse;
    }
}
