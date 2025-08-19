package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h03, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191400h03 {
    public static final /* synthetic */ C1191400h03 LIZ = new C1191400h03();
    public static final C2359811HIy LIZIZ = new InterfaceC2359801HIx() { // from class: X.1HIy
        @Override // X.InterfaceC2359801HIx
        public final void LIZJ(BottomBarConfig bottomBarConfig) {
        }

        @Override // X.InterfaceC2359801HIx
        public final String LJ() {
            return "";
        }

        @Override // X.InterfaceC2359801HIx
        public final boolean LJIIJJI(FragmentActivity fragmentActivity) {
            return false;
        }

        @Override // X.InterfaceC2359801HIx
        public final Object LJIIL(Aweme aweme, Integer num, Boolean bool, Integer num2, SearchCardUiInfo searchCardUiInfo, Data data) {
            return null;
        }

        @Override // X.InterfaceC2359801HIx
        public final boolean LJIILIIL(FragmentActivity fragmentActivity) {
            return false;
        }

        @Override // X.InterfaceC2359801HIx
        public final boolean LJIILL(Context context) {
            return false;
        }

        @Override // X.InterfaceC2359801HIx
        public final C1HJM LIZIZ() {
            C1HJM.LIZ.getClass();
            return C1HJR.LIZIZ;
        }

        @Override // X.InterfaceC2359801HIx
        public final PublishCallback LIZLLL() {
            return new PublishCallback() { // from class: com.ss.android.ugc.aweme.service.topic.ISearchTopicService$getHotSpotPublishCallback$1
                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public String getTag() {
                    return "HotSpotPublishCallback";
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onFinish(EndResult endResult, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onFinish(this, endResult, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onNoClickProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onProgress(int i, PublishModel publishModel) {
                    PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                public void onStageUpdateV2(String str, float f) {
                    PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
                @Deprecated(message = "请使用onStageUpdateV2")
                public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                    PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
                }
            };
        }

        @Override // X.InterfaceC2359801HIx
        public final C1HJ6 LJIILJJIL() {
            C1HJ6.LIZ.getClass();
            return C1HJP.LIZIZ;
        }

        @Override // X.InterfaceC2359801HIx
        public final C1HJL LJFF(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return null;
        }

        @Override // X.InterfaceC2359801HIx
        public final InterfaceC2359831HJa LJI(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return null;
        }

        @Override // X.InterfaceC2359801HIx
        public final C1HJW LJII(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return null;
        }

        @Override // X.InterfaceC2359801HIx
        public final SearchTagConfig LJIIIIZZ(C1344930kzg params) {
            Intrinsics.checkNotNullParameter(params, "params");
            return null;
        }

        @Override // X.InterfaceC2359801HIx
        public final InterfaceC2248008kd LJIIIZ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return null;
        }

        @Override // X.InterfaceC2359801HIx
        public final void LIZ(Context context, C1344930kzg params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
        }

        @Override // X.InterfaceC2359801HIx
        public final void LJIIJ(Context context, C1344930kzg params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
        }
    };
}
