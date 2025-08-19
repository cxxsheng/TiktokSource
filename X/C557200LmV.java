package X;

import android.os.SystemClock;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.abtest.ImEnterGroupApplySetting;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.group.review.EnterGroupReviewModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS32S0300100_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0LmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557200LmV extends C2244551CmQ<EnterGroupReviewModel, C0XH9<C561140Lsr>> {
    @Override // X.C2244551CmQ
    public final void showLoading() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            if (((EnterGroupReviewModel) t2).e) {
                ((C0XH9) this.mView).showLoadMoreLoading();
            } else {
                ((C0XH9) this.mView).showLoading();
            }
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        T t2 = this.mModel;
        boolean z = true;
        if (t2 != 0 && this.mView != 0) {
            EnterGroupReviewModel enterGroupReviewModel = (EnterGroupReviewModel) t2;
            if (enterGroupReviewModel.e) {
                C0XH9 c0xh9 = (C0XH9) this.mView;
                List<C561140Lsr> list = enterGroupReviewModel.f;
                if (!enterGroupReviewModel.c || list == null || list.isEmpty()) {
                    z = false;
                }
                c0xh9.onLoadMoreResult(list, z);
                return;
            }
            ((C0XH9) this.mView).onRefreshResult(enterGroupReviewModel.f, enterGroupReviewModel.c);
        }
    }

    public final void loadMore() {
        final EnterGroupReviewModel enterGroupReviewModel = (EnterGroupReviewModel) this.mModel;
        if (enterGroupReviewModel != null) {
            enterGroupReviewModel.e = true;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            C20432514qW c20432514qWLIZ = C20433114qc.LIZ();
            long j = enterGroupReviewModel.d;
            int fetchApplyPageCount = ((ImEnterGroupApplySetting.Config) ImEnterGroupApplySetting.LIZIZ.getValue()).getFetchApplyPageCount();
            IRequestListener2<ConversationAuditListResult> iRequestListener2 = new IRequestListener2<ConversationAuditListResult>() { // from class: X.0Lt2
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                }

                /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.Iterator] */
                /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) throws JSONException {
                    List<InterfaceC410620Fwf> list = enterGroupReviewModel.mNotifyListeners;
                    if (list != null) {
                        objectRef.element = list.iterator();
                        while (objectRef.element.hasNext()) {
                            Ref.ObjectRef<InterfaceC410620Fwf> objectRef3 = objectRef2;
                            ?? next = objectRef.element.next();
                            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.INotifyListener");
                            objectRef3.element = next;
                            objectRef2.element.onFailed(null);
                        }
                    }
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    enterGroupReviewModel.LJIIJJI(false, false, iMError, jElapsedRealtime2, jElapsedRealtime2, 0L, null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(ConversationAuditListResult conversationAuditListResult, IMError iMError) {
                    ThreadExtensionKt.LIZ(new ALambdaS32S0300100_13(jElapsedRealtime, conversationAuditListResult, enterGroupReviewModel, iMError, 2));
                }
            };
            long j2 = enterGroupReviewModel.b;
            c20432514qWLIZ.getClass();
            C20432514qW.LIZJ("loadMoreAuditList");
            C20433614qh.LIZLLL().LLLLLZL(j, fetchApplyPageCount, j2, iRequestListener2);
        }
        showLoading();
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            if (((EnterGroupReviewModel) t2).e) {
                ((C0XH9) this.mView).showLoadMoreError(exc);
            } else {
                ((C0XH9) this.mView).showLoadError(exc);
            }
        }
    }
}
