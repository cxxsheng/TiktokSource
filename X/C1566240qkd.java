package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566240qkd implements QModel {
    public final String a;
    public final ViewStub b;
    public final Fragment c;
    public final Context d;
    public final AdLynxContainerModel e;
    public final C1566250qke f;
    public final C1572920qvP g;
    public final Bundle h;
    public final IResourceLoadDepend i;
    public final IBridgeMethodProvider j;
    public final Function0<Unit> k;
    public final Function0<String> l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1566240qkd)) {
            return false;
        }
        C1566240qkd c1566240qkd = (C1566240qkd) obj;
        return Intrinsics.areEqual(this.a, c1566240qkd.a) && Intrinsics.areEqual(this.b, c1566240qkd.b) && Intrinsics.areEqual(this.c, c1566240qkd.c) && Intrinsics.areEqual(this.d, c1566240qkd.d) && Intrinsics.areEqual(this.e, c1566240qkd.e) && Intrinsics.areEqual(this.f, c1566240qkd.f) && Intrinsics.areEqual(this.g, c1566240qkd.g) && Intrinsics.areEqual(this.h, c1566240qkd.h) && Intrinsics.areEqual(this.i, c1566240qkd.i) && Intrinsics.areEqual(this.j, c1566240qkd.j) && Intrinsics.areEqual(this.k, c1566240qkd.k) && Intrinsics.areEqual(this.l, c1566240qkd.l);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ViewStub viewStub = this.b;
        int iHashCode2 = (iHashCode + (viewStub == null ? 0 : viewStub.hashCode())) * 31;
        Fragment fragment = this.c;
        int iHashCode3 = (((iHashCode2 + (fragment == null ? 0 : fragment.hashCode())) * 31) + this.d.hashCode()) * 31;
        AdLynxContainerModel adLynxContainerModel = this.e;
        return ((((((((((((((iHashCode3 + (adLynxContainerModel != null ? adLynxContainerModel.hashCode() : 0)) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        return "AdHybridInteractionModel(awemeId=" + this.a + ", containerStub=" + this.b + ", fragment=" + this.c + ", context=" + this.d + ", lynxModel=" + this.e + ", logModel=" + this.f + ", adTraceLogModel=" + this.g + ", params=" + this.h + ", resourceLoadDepend=" + this.i + ", bridgeMethodProvider=" + this.j + ", openCallback=" + this.k + ", getShowingAwemeId=" + this.l + ')';
    }

    public C1566240qkd(String str, ViewStub viewStub, Fragment fragment, FragmentActivity context, AdLynxContainerModel adLynxContainerModel, C1566250qke logModel, C1572920qvP adTraceLogModel, Bundle params, IResourceLoadDepend resourceLoadDepend, C1566040qkJ bridgeMethodProvider, Function0 openCallback, Function0 getShowingAwemeId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        Intrinsics.checkNotNullParameter(adTraceLogModel, "adTraceLogModel");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resourceLoadDepend, "resourceLoadDepend");
        Intrinsics.checkNotNullParameter(bridgeMethodProvider, "bridgeMethodProvider");
        Intrinsics.checkNotNullParameter(openCallback, "openCallback");
        Intrinsics.checkNotNullParameter(getShowingAwemeId, "getShowingAwemeId");
        this.a = str;
        this.b = viewStub;
        this.c = fragment;
        this.d = context;
        this.e = adLynxContainerModel;
        this.f = logModel;
        this.g = adTraceLogModel;
        this.h = params;
        this.i = resourceLoadDepend;
        this.j = bridgeMethodProvider;
        this.k = openCallback;
        this.l = getShowingAwemeId;
    }
}
