package X;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0y8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1850260y8j implements InterfaceC1849940y8D {
    public final /* synthetic */ BaseUserViewHolder LIZ;

    @Override // X.InterfaceC1849940y8D
    public final AppCompatTextView LIZIZ() {
        return this.LIZ.k;
    }

    @Override // X.InterfaceC1849940y8D
    public final RemoteImageView LIZJ() {
        return this.LIZ.f10836m;
    }

    @Override // X.InterfaceC1849940y8D
    public final View LIZLLL() {
        return this.LIZ.n;
    }

    @Override // X.InterfaceC1849940y8D
    public List<View> LJFF() {
        ArrayList arrayList = new ArrayList();
        BaseUserViewHolder baseUserViewHolder = this.LIZ;
        ImageView imageView = baseUserViewHolder.g;
        if (imageView != null) {
            arrayList.add(imageView);
        }
        RemoteImageView remoteImageView = baseUserViewHolder.h;
        if (remoteImageView != null) {
            arrayList.add(remoteImageView);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1849940y8D
    public final String getAweType() {
        BaseUserViewHolder baseUserViewHolder = this.LIZ;
        RecommendFriendsInfo recommendFriendsInfo = baseUserViewHolder.f10837t;
        if (recommendFriendsInfo == null) {
            return "recommend";
        }
        String strO2 = this.LIZ.o2(Boolean.valueOf(baseUserViewHolder.m2(recommendFriendsInfo).getFirst().booleanValue()));
        if (strO2 == null) {
            return "recommend";
        }
        return strO2;
    }

    public C1850260y8j(BaseUserViewHolder baseUserViewHolder) {
        this.LIZ = baseUserViewHolder;
    }
}
