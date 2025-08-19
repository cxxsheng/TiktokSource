package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImItem;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentLongPressImModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.service.ImContactService;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.FakeMoreIMContact;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.ImCommentComponentProvider;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0e9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082170e9s extends ImContactService implements IExternalContactService {
    public static final C1082170e9s LIZIZ = new C1082170e9s();

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactService
    public final C1311390k7a LJJJLZIJ(final FragmentActivity fragmentActivity) {
        ViewModelProvider viewModelProviderOf;
        if (fragmentActivity != null && (viewModelProviderOf = ViewModelProviders.of(fragmentActivity, new ViewModelProvider.Factory(fragmentActivity) { // from class: X.0e8G
            public final LifecycleOwner a;

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            {
                Intrinsics.checkNotNullParameter(fragmentActivity, "lifecycleOwner");
                this.a = fragmentActivity;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C1311390k7a(this.a);
            }
        })) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("messages_fragment_view_model_");
            sb.append(fragmentActivity);
            return (C1311390k7a) viewModelProviderOf.get(StringBuilderCache.release(sb), C1311390k7a.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactService
    public final void LJJJJIZL(InterfaceC1082190e9u callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null && str.length() != 0) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = str;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "E-Project";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS153S1100000_28(callback, str, 7));
            return;
        }
        callback.onFail(1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactService
    public final Pair<Boolean, Integer> LJJIIJ(QUIModule module, IMContact iMContact) {
        AbstractC1066610dkm abstractC1066610dkm;
        CommentLongPressImModel commentLongPressImModel;
        Intrinsics.checkNotNullParameter(module, "module");
        QIPresenter qIPresenterPresenter = module.presenter();
        if ((qIPresenterPresenter instanceof C1066570dki) && (abstractC1066610dkm = (AbstractC1066610dkm) qIPresenterPresenter) != null && abstractC1066610dkm.a != null) {
            AbstractC1069140dor abstractC1069140dorZ = abstractC1066610dkm.Z();
            if ((abstractC1069140dorZ instanceof CommentLongPressImModel) && (commentLongPressImModel = (CommentLongPressImModel) abstractC1069140dorZ) != null) {
                return new Pair<>(Boolean.valueOf(Intrinsics.areEqual(commentLongPressImModel.f10671m, iMContact)), Integer.valueOf(commentLongPressImModel.g));
            }
        }
        return new Pair<>(Boolean.FALSE, -1);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactService
    public final void LJJIZ(final CommentActionParams params, final ImCommentComponentProvider.SocialCoreModel qModel, final C1069070dok rootModel, final Function1 cb) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(rootModel, "rootModel");
        Intrinsics.checkNotNullParameter(cb, "cb");
        DefaultFlavorService.LIZIZ().isImReduction();
        System.currentTimeMillis();
        IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.0diE
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                C1064820dht c1064820dht;
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (rootModel.f != null && (c1064820dht = (C1064820dht) params.LIZJ(C1064820dht.class, null)) != null && (mutableLiveData = c1064820dht.a) != null) {
                    mutableLiveData.setValue(Boolean.FALSE);
                }
                cb.invoke(CollectionsKt__CollectionsKt.emptyList());
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
                C1064820dht c1064820dht;
                MutableLiveData<Boolean> mutableLiveData;
                boolean z;
                C1064820dht c1064820dht2;
                MutableLiveData<Boolean> mutableLiveData2;
                Intrinsics.checkNotNullParameter(list, "list");
                if (list.isEmpty()) {
                    if (rootModel.f != null && (c1064820dht2 = (C1064820dht) params.LIZJ(C1064820dht.class, null)) != null && (mutableLiveData2 = c1064820dht2.a) != null) {
                        mutableLiveData2.setValue(Boolean.FALSE);
                    }
                    cb.invoke(CollectionsKt__CollectionsKt.emptyList());
                    return;
                }
                list.add(new FakeMoreIMContact());
                ((ArrayList) C1065040diF.LIZ).addAll(list);
                ArrayList arrayList = new ArrayList();
                for (IMContact iMContact : list) {
                    AbstractC1069060doj abstractC1069060doj = params;
                    if (abstractC1069060doj instanceof CommentActionParams) {
                        CommentActionParams commentActionParams = (CommentActionParams) abstractC1069060doj;
                        AbstractC1069140dor abstractC1069140dor = qModel;
                        C1069070dok c1069070dok = rootModel;
                        String str = commentActionParams.LJIIIZ;
                        CommentRoot<?> commentRoot = commentActionParams.LJI;
                        Comment comment = commentActionParams.LJIIIIZZ;
                        VideoCommentPageParam videoCommentPageParam = commentActionParams.LJIIL;
                        if (commentRoot != null && C1052020dNF.LJIIZILJ(commentRoot)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        CommentLongPressImModel commentLongPressImModel = new CommentLongPressImModel(str, commentRoot, comment, iMContact, C1064410dhE.LIZJ(videoCommentPageParam, z, commentActionParams.LJIIIIZZ), null);
                        commentLongPressImModel.LJIILJJIL(abstractC1069140dor.getActivity());
                        commentLongPressImModel.b = abstractC1069140dor.b;
                        commentLongPressImModel.i = abstractC1069140dor.LJIIIIZZ();
                        commentLongPressImModel.LIZ(abstractC1069140dor.LJIIL());
                        Constructor<?>[] constructors = CommentLongPressImItem.class.getConstructors();
                        Intrinsics.checkNotNull(constructors);
                        Object objNewInstance = ((Constructor) ArraysKt___ArraysKt.first(constructors)).newInstance(-1);
                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem");
                        ChannelItem channelItem = (ChannelItem) objNewInstance;
                        c1069070dok.j.put(channelItem.LJIIZILJ(), commentLongPressImModel);
                        arrayList.add(channelItem);
                    }
                }
                cb.invoke(arrayList);
                if (rootModel.f != null && (c1064820dht = (C1064820dht) params.LIZJ(C1064820dht.class, null)) != null && (mutableLiveData = c1064820dht.a) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalContactService
    public final void LJJLIIIJLLLLLLLZ(C1086920eHX c1086920eHX, SocialCoreModel qModel, int i, String enterFrom, View container, RecyclerView recycleView, QContext qContext, C1069150dos mRootModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
        new C1082510eAQ(container, recycleView, qContext, mRootModel, c1086920eHX).LJIIIZ(qModel, mRootModel, i, enterFrom);
    }
}
