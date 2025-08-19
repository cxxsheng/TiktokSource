package X;

import android.os.Message;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.image_template.api.ImageTemplateDetailAPi;
import com.ss.android.ugc.aweme.image_template.model.ImageTemplateDetailListModel;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431380Gp3 extends AbstractC1023460cdB<Aweme, ImageTemplateDetailListModel> {
    public long a = -1;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((ImageTemplateDetailListModel) t2).getAwemeList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        T t2 = this.mData;
        if (t2 != 0) {
            if (Intrinsics.areEqual(((ImageTemplateDetailListModel) t2).getHasMore(), Boolean.FALSE) && CollectionUtils.isEmpty(getItems())) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        Boolean hasMore;
        T t2 = this.mData;
        if (t2 == 0 || (hasMore = ((ImageTemplateDetailListModel) t2).getHasMore()) == null || !hasMore.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        Aweme deleteItem = aweme;
        Intrinsics.checkNotNullParameter(deleteItem, "deleteItem");
        return C21629519e6.LIZIZ(getItems(), deleteItem, this.mNotifyListeners);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        LJIIJJI(0L, (String) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.image_template.model.ImageTemplateDetailListModel] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<Aweme> list) {
        if (this.mData == 0) {
            this.mData = new ImageTemplateDetailListModel();
        }
        ((ImageTemplateDetailListModel) this.mData).setHasMore(Boolean.TRUE);
        ((ImageTemplateDetailListModel) this.mData).setAwemeList((ArrayList) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        if (isDataEmpty()) {
            cursor = 0;
        } else {
            cursor = ((ImageTemplateDetailListModel) this.mData).getCursor();
        }
        LJIIJJI(cursor, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.ss.android.ugc.aweme.image_template.model.ImageTemplateDetailListModel, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean z;
        ArrayList<Aweme> awemeList;
        int iIntValue;
        Aweme aweme;
        Aweme aweme2;
        ?? r9 = (ImageTemplateDetailListModel) obj;
        if (r9 == 0 || (CollectionUtils.isEmpty(r9.getAwemeList()) && Intrinsics.areEqual(r9.getHasMore(), Boolean.FALSE))) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            Intrinsics.checkNotNull(r9);
            ArrayList<Aweme> awemeList2 = r9.getAwemeList();
            if (awemeList2 != null) {
                Integer numValueOf = Integer.valueOf(awemeList2.size());
                int i = 0;
                while (true) {
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (i >= iIntValue) {
                        break;
                    }
                    ArrayList<Aweme> awemeList3 = r9.getAwemeList();
                    if (awemeList3 != null) {
                        aweme = awemeList3.get(i);
                    } else {
                        aweme = null;
                    }
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                    if (awemeLLIIIZ != null) {
                        ArrayList<Aweme> awemeList4 = r9.getAwemeList();
                        if (awemeList4 != null && (aweme2 = awemeList4.get(i)) != null) {
                            awemeLLIIIZ.setIsTop(aweme2.getIsTop());
                        }
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLLIIIZ.getAid());
                        sb.append("11000");
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), r9.getRid());
                        ArrayList<Aweme> awemeList5 = r9.getAwemeList();
                        if (awemeList5 != null) {
                            awemeList5.set(i, awemeLLIIIZ);
                        }
                        if (r9.getLogPb() != null) {
                            C1972707hK.LIZ.LJII(r9.getLogPb(), r9.getRid());
                        }
                    }
                    i++;
                }
            }
            int i2 = this.mListQueryType;
            if (i2 != 1) {
                if (i2 == 4) {
                    ArrayList<Aweme> awemeList6 = r9.getAwemeList();
                    if (awemeList6 != null && (awemeList = ((ImageTemplateDetailListModel) this.mData).getAwemeList()) != null) {
                        awemeList.addAll(awemeList6);
                    }
                    ((ImageTemplateDetailListModel) this.mData).setCursor(r9.getCursor());
                    ImageTemplateDetailListModel imageTemplateDetailListModel = (ImageTemplateDetailListModel) this.mData;
                    Boolean hasMore = r9.getHasMore();
                    if (hasMore == null) {
                        hasMore = Boolean.FALSE;
                    }
                    imageTemplateDetailListModel.setHasMore(hasMore);
                    return;
                }
                return;
            }
            this.mData = r9;
            return;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            ((ImageTemplateDetailListModel) t2).setHasMore(Boolean.FALSE);
        }
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int i;
        if (this.a > 0) {
            Intrinsics.checkNotNull(message);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("duration", Long.valueOf(jCurrentTimeMillis));
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            Object obj = message.obj;
            if (obj instanceof Exception) {
                eventJsonBuilderNewBuilder2.addValuePair("error_code", (Integer) (-1));
                Object obj2 = message.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Exception");
                eventJsonBuilderNewBuilder2.addValuePair("error_msg", ((Throwable) obj2).getMessage());
            } else {
                if (obj instanceof BaseResponse) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
                    if (((BaseResponse) obj).status_code != 0) {
                        Object obj3 = message.obj;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
                        eventJsonBuilderNewBuilder2.addValuePair("error_code", Integer.valueOf(((BaseResponse) obj3).status_code));
                        Object obj4 = message.obj;
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
                        eventJsonBuilderNewBuilder2.addValuePair("error_msg", ((BaseResponse) obj4).status_msg);
                    }
                }
                i = 1;
                TerminalMonitor.monitorStatusAndDuration("image_template_detail_load", i, eventJsonBuilderNewBuilder.build(), eventJsonBuilderNewBuilder2.build());
                this.a = -1L;
            }
            i = 0;
            TerminalMonitor.monitorStatusAndDuration("image_template_detail_load", i, eventJsonBuilderNewBuilder.build(), eventJsonBuilderNewBuilder2.build());
            this.a = -1L;
        }
        super.handleMsg(message);
    }

    public final void LJIIJJI(final long j, final String str) {
        if (C10W6.LJIIIZ()) {
            return;
        }
        this.a = System.currentTimeMillis();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0Gp5
            @Override // java.util.concurrent.Callable
            public final Object call() throws ExecutionException, InterruptedException {
                String str2 = ImageTemplateDetailAPi.LIZ;
                String imageTempId = str;
                long j2 = j;
                Intrinsics.checkNotNullParameter(imageTempId, "imageTempId");
                ImageTemplateDetailListModel imageTemplateDetailListModel = ((ImageTemplateDetailAPi.ImageTempDetail) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(ImageTemplateDetailAPi.LIZ, null).create(ImageTemplateDetailAPi.ImageTempDetail.class)).getImageTempDetailList(imageTempId, j2, ImageTemplateDetailAPi.LIZIZ).get();
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("status", (Integer) 1);
                TerminalMonitor.monitorCommonLog("image_template_detail_load", eventJsonBuilderNewBuilder.build());
                Intrinsics.checkNotNull(imageTemplateDetailListModel);
                return imageTemplateDetailListModel;
            }
        }, 0);
    }
}
