package Y;

import X.C09E0;
import X.C1046110dDi;
import X.C1060930dbc;
import X.C1095804Af;
import X.C1181120gjT;
import X.C1894850zIe;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonIOException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.CircleProgressView;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.socialnotice.view.delegate.CmtFastReplyOptDelegate;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes18.dex */
public class AContinuationS672S0100000_24 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            default:
                return null;
        }
    }

    public AContinuationS672S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$3(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        ((C1894850zIe) aContinuationS672S0100000_24.l0).cancel();
        return Unit.INSTANCE;
    }

    public static final Object then$6(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = (FriendFeedImInteractionPresenter) aContinuationS672S0100000_24.l0;
        if (friendFeedImInteractionPresenter.i) {
            FriendFeedImInteractionPresenter.Z(friendFeedImInteractionPresenter, "newStrategy_renderFirstDelay");
            return null;
        }
        return null;
    }

    public static final Object then$7(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        FriendFeedImInteractionPresenter friendFeedImInteractionPresenter = (FriendFeedImInteractionPresenter) aContinuationS672S0100000_24.l0;
        if (friendFeedImInteractionPresenter.i) {
            FriendFeedImInteractionPresenter.Z(friendFeedImInteractionPresenter, "renderFirstDelay");
            return null;
        }
        return null;
    }

    public static final Object then$1(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) throws Exception {
        if (!task.isFaulted()) {
            C1046110dDi c1046110dDi = (C1046110dDi) aContinuationS672S0100000_24.l0;
            CommentItemList commentItemList = (CommentItemList) task.getResult();
            CommentFetchModel.LJJIIZ(c1046110dDi, commentItemList, 0, false, 6);
            return commentItemList;
        }
        throw task.getError();
    }

    public static final Object then$2(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) throws Exception {
        if (!task.isFaulted()) {
            C1046110dDi c1046110dDi = (C1046110dDi) aContinuationS672S0100000_24.l0;
            CommentItemList commentItemList = (CommentItemList) task.getResult();
            CommentFetchModel.LJJIIZ(c1046110dDi, commentItemList, 0, false, 6);
            return commentItemList;
        }
        throw task.getError();
    }

    public static final Object then$4(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        TextView textView = ((IMContactDescItemLayout) aContinuationS672S0100000_24.l0).a;
        if (textView != null) {
            textView.setText(UGFileUtilsKt.getContext().getResources().getString(R.string.__res_0x7f111aef));
        }
        CircleProgressView circleProgressView = ((IMContactDescItemLayout) aContinuationS672S0100000_24.l0).n;
        if (circleProgressView != null) {
            circleProgressView.setVisibility(8);
        }
        RemoteImageView remoteImageView = ((IMContactDescItemLayout) aContinuationS672S0100000_24.l0).c;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
            remoteImageView.setActualImageResource(R.drawable.__res_0x7f0815c2);
            return null;
        }
        return null;
    }

    public static final Object then$5(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        ((OptionDescItemLayout) aContinuationS672S0100000_24.l0).LIZ(UGFileUtilsKt.getContext().getResources().getString(R.string.__res_0x7f111aef));
        CircleProgressView circleProgressView = ((OptionDescItemLayout) aContinuationS672S0100000_24.l0).c;
        if (circleProgressView != null) {
            circleProgressView.setVisibility(8);
        }
        ImageView mIconView = ((OptionDescItemLayout) aContinuationS672S0100000_24.l0).getMIconView();
        if (mIconView != null) {
            mIconView.setVisibility(0);
            mIconView.setImageResource(R.drawable.__res_0x7f0815c2);
            return null;
        }
        return null;
    }

    public static final Object then$8(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        Bitmap bitmap = (Bitmap) task.getResult();
        if (bitmap != null) {
            C1095804Af c1095804Af = new C1095804Af(CmtFastReplyOptDelegate.LIZIZ() / 2, bitmap);
            c1095804Af.setBounds(0, 0, CmtFastReplyOptDelegate.LIZIZ(), CmtFastReplyOptDelegate.LIZIZ());
            CmtFastReplyOptDelegate.LIZ = c1095804Af;
            ((TextView) aContinuationS672S0100000_24.l0).setCompoundDrawables(c1095804Af, null, null, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        boolean z;
        List<? extends Comment> list;
        BaseResponse baseResponse = (BaseResponse) task.getResult();
        boolean z2 = true;
        if (baseResponse != null && baseResponse.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            Function4 function4 = (Function4) aContinuationS672S0100000_24.l0;
            if (function4 == null) {
                return null;
            }
            Boolean bool = Boolean.TRUE;
            CommentItemList commentItemList = (CommentItemList) task.getResult();
            if (commentItemList != null) {
                list = commentItemList.items;
            } else {
                list = null;
            }
            CommentItemList commentItemList2 = (CommentItemList) task.getResult();
            if (commentItemList2 == null || !commentItemList2.hasMore) {
                z2 = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z2);
            CommentItemList commentItemList3 = (CommentItemList) task.getResult();
            if (commentItemList3 != null) {
                lValueOf = Long.valueOf(commentItemList3.cursor);
            }
            function4.invoke(bool, list, boolValueOf, lValueOf);
            return Unit.INSTANCE;
        }
        Function4 function42 = (Function4) aContinuationS672S0100000_24.l0;
        if (function42 == null) {
            return null;
        }
        Boolean bool2 = Boolean.FALSE;
        function42.invoke(bool2, null, bool2, null);
        return Unit.INSTANCE;
    }

    public static final Object then$9(AContinuationS672S0100000_24 aContinuationS672S0100000_24, Task task) {
        String string;
        List<TypeWords> listLIZ;
        TypeWords typeWords;
        List<Word> listLIZLLL;
        CommentExtraInfo extraInfo;
        List<TypeWords> listLIZ2;
        TypeWords typeWords2;
        C1060930dbc c1060930dbc = new C1060930dbc();
        if (task.isCompleted()) {
            if (!task.isFaulted() && !task.isCancelled()) {
                SuggestWordResponse suggestWordResponse = (SuggestWordResponse) task.getResult();
                if (suggestWordResponse != null && (listLIZ2 = suggestWordResponse.LIZ()) != null && (typeWords2 = listLIZ2.get(0)) != null) {
                    try {
                        c1060930dbc.LIZIZ = GsonProtectorUtils.toJson(C09E0.LIZ(), typeWords2);
                    } catch (JsonIOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.uti.CommentSuggestWordFetcher$request$1", "the2", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                        C1181120gjT.LIZJ("CommentSuggestWordFetcher", "", e);
                    }
                }
                SuggestWordResponse suggestWordResponse2 = (SuggestWordResponse) task.getResult();
                if (suggestWordResponse2 != null && (listLIZ = suggestWordResponse2.LIZ()) != null && (typeWords = listLIZ.get(0)) != null && (listLIZLLL = typeWords.LIZLLL()) != null && listLIZLLL.size() != 0) {
                    Iterator<T> it = listLIZLLL.iterator();
                    int i = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Word word = (Word) next;
                            Params params = word.getParams();
                            if (params != null && (extraInfo = params.getExtraInfo()) != null && extraInfo.getDisplay()) {
                                c1060930dbc.LIZ = word;
                                c1060930dbc.LIZJ = i;
                                break;
                            }
                            i = i2;
                        } else {
                            c1060930dbc.LIZ = listLIZLLL.get(0);
                            break;
                        }
                    }
                }
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Exception error = task.getError();
                if (error != null) {
                    string = error.toString();
                } else {
                    string = null;
                }
                eventMapBuilderNewBuilder.appendParam("error", string);
                eventMapBuilderNewBuilder.appendParam("is_cancelled", Boolean.valueOf(task.isCancelled()));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_search_api_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.util.CommentSuggestWordFetcher", "com.ss.android.ugc.aweme.search.util.CommentSuggestWordFetcher$request$1", "then", "(Lbolts/Task;)V", "0");
            }
        }
        ((Function1) aContinuationS672S0100000_24.l0).invoke(c1060930dbc);
        return Unit.INSTANCE;
    }
}
