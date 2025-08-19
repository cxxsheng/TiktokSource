package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.lvideo.EpisodeInfoList;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIK, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XIK {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC850420XHp LIZ(FragmentActivity lifecycleOwner) {
        InterfaceC850420XHp shareModel;
        String key;
        InterfaceC850420XHp shareModel2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        C0XIM c0xim = (C0XIM) C788130Up6.LJFF(C0XIM.class, lifecycleOwner);
        if (c0xim == null || (shareModel = c0xim.getShareModel()) == null) {
            shareModel = new InterfaceC850420XHp() { // from class: X.0XIJ
                @Override // X.InterfaceC850420XHp
                public final MetaInfo2 HQ0(String albumId) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                    return null;
                }

                @Override // X.InterfaceC850420XHp
                public final void LLIIIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                }

                @Override // X.InterfaceC850420XHp
                public final void WP(Aweme aweme, String aid) {
                    Intrinsics.checkNotNullParameter(aid, "aid");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                }

                @Override // X.InterfaceC850420XHp
                public final EpisodeInfoList hi1(int i, String albumId) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                    return null;
                }

                @Override // X.InterfaceC850420XHp
                public final void jK(String albumId, AwemeListResp awemeListResp) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                    Intrinsics.checkNotNullParameter(awemeListResp, "awemeListResp");
                }

                @Override // X.InterfaceC850420XHp
                public final void ku0(String albumId, AwemeListResp list) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                    Intrinsics.checkNotNullParameter(list, "list");
                }

                @Override // X.InterfaceC850420XHp
                public final AwemeListResp o00(int i, String albumId) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                    return null;
                }

                @Override // X.InterfaceC850420XHp
                public final void pu(String albumId, MetaInfo2 metaInfo) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                    Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                }

                @Override // X.InterfaceC850420XHp
                public final Aweme sv(String aid) {
                    Intrinsics.checkNotNullParameter(aid, "aid");
                    return null;
                }

                @Override // X.InterfaceC850420XHp
                public final void tP(String albumId, EpisodeInfoList list) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                    Intrinsics.checkNotNullParameter(list, "list");
                }

                @Override // X.InterfaceC850420XHp
                public final boolean tx0(Aweme currentItem) {
                    Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                    return false;
                }

                @Override // X.InterfaceC850420XHp
                public final void uN(String albumId) {
                    Intrinsics.checkNotNullParameter(albumId, "albumId");
                }

                @Override // X.InterfaceC850420XHp
                public final Aweme yd0(Aweme currentItem) {
                    Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                    return null;
                }

                @Override // X.InterfaceC850420XHp
                public final void zA(Aweme aweme, String aid) {
                    Intrinsics.checkNotNullParameter(aid, "aid");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                }
            };
        }
        if ((shareModel instanceof C0XIJ) && (lifecycleOwner instanceof AmeSSActivity)) {
            Intent intent = ((AmeActivity) lifecycleOwner).getIntent();
            if (intent != null) {
                key = intent.getStringExtra("long_video_plus_share_key");
            } else {
                key = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(key)) {
                Intrinsics.checkNotNull(key);
                Intrinsics.checkNotNullParameter(key, "key");
                C0XIM c0xim2 = (C0XIM) C788130Up6.LJI(C0XIM.class, key);
                if (c0xim2 == null || (shareModel2 = c0xim2.getShareModel()) == null) {
                    return new InterfaceC850420XHp() { // from class: X.0XIJ
                        @Override // X.InterfaceC850420XHp
                        public final MetaInfo2 HQ0(String albumId) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            return null;
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void LLIIIZ(Aweme aweme) {
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void WP(Aweme aweme, String aid) {
                            Intrinsics.checkNotNullParameter(aid, "aid");
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                        }

                        @Override // X.InterfaceC850420XHp
                        public final EpisodeInfoList hi1(int i, String albumId) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            return null;
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void jK(String albumId, AwemeListResp awemeListResp) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            Intrinsics.checkNotNullParameter(awemeListResp, "awemeListResp");
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void ku0(String albumId, AwemeListResp list) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            Intrinsics.checkNotNullParameter(list, "list");
                        }

                        @Override // X.InterfaceC850420XHp
                        public final AwemeListResp o00(int i, String albumId) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            return null;
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void pu(String albumId, MetaInfo2 metaInfo) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
                        }

                        @Override // X.InterfaceC850420XHp
                        public final Aweme sv(String aid) {
                            Intrinsics.checkNotNullParameter(aid, "aid");
                            return null;
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void tP(String albumId, EpisodeInfoList list) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                            Intrinsics.checkNotNullParameter(list, "list");
                        }

                        @Override // X.InterfaceC850420XHp
                        public final boolean tx0(Aweme currentItem) {
                            Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                            return false;
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void uN(String albumId) {
                            Intrinsics.checkNotNullParameter(albumId, "albumId");
                        }

                        @Override // X.InterfaceC850420XHp
                        public final Aweme yd0(Aweme currentItem) {
                            Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                            return null;
                        }

                        @Override // X.InterfaceC850420XHp
                        public final void zA(Aweme aweme, String aid) {
                            Intrinsics.checkNotNullParameter(aid, "aid");
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                        }
                    };
                }
                return shareModel2;
            }
            return shareModel;
        }
        return shareModel;
    }
}
