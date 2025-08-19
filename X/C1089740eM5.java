package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.im.abtest.IMRemoveChatFromOutSideSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0eM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089740eM5 extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public final List<String> a;
    public String b;
    public final MutableLiveData<List<List<AbstractC1089880eMJ>>> c;
    public final List<String> d;
    public boolean e;
    public boolean f;
    public final List<String> g;

    public C1089740eM5() {
        ShareFunctionKey shareFunctionKey = ShareFunctionKey.CHAT_MERGE;
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ShareFunctionKey.SHARE_COPY_TOKEN.getFunctionKey(), shareFunctionKey.getFunctionKey(), ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.WEXIN_MOMENTS.getFunctionKey(), ShareFunctionKey.WEIBO.getFunctionKey(), ShareFunctionKey.QQ.getFunctionKey(), ShareFunctionKey.QQ_ZONE.getFunctionKey(), ShareFunctionKey.TOUTIAO.getFunctionKey(), ShareFunctionKey.LARK.getFunctionKey(), ShareFunctionKey.MORE.getFunctionKey());
        if (((Boolean) IMRemoveChatFromOutSideSetting.LIZ.getValue()).booleanValue()) {
            listMutableListOf.remove(shareFunctionKey.getFunctionKey());
        }
        this.a = listMutableListOf;
        this.c = new MutableLiveData<>();
        this.d = new ArrayList();
        this.g = new ArrayList();
    }
}
