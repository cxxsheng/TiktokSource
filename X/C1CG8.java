package X;

import com.ss.android.ugc.aweme.profile.PostSerialType;

/* renamed from: X.1CG8, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CG8 {
    public static final PostSerialType LIZ(int i) {
        PostSerialType postSerialType = PostSerialType.UNSUPPORTED;
        if (i != postSerialType.getServerCode()) {
            PostSerialType postSerialType2 = PostSerialType.SERVER_ERROR;
            if (i != postSerialType2.getServerCode()) {
                postSerialType2 = PostSerialType.UNSETTED;
                if (i != postSerialType2.getServerCode()) {
                    postSerialType2 = PostSerialType.STAGGER_LAYOUT;
                    if (i != postSerialType2.getServerCode()) {
                        postSerialType2 = PostSerialType.GRID_LAYOUT;
                        if (i == postSerialType2.getServerCode()) {
                        }
                    }
                }
            }
            return postSerialType2;
        }
        return postSerialType;
    }
}
