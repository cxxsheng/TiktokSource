package cn.ever.cloud.android.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class Album {
    public final long albumId;
    public final Lazy cover$delegate;
    public Long coverLink;
    public String coverMd5;
    public final long createAt;
    public Function2<? super Long, ? super Continuation<? super Asset>, ? extends Object> getCoverClosure;
    public final boolean isDeleted;
    public final String name;
    public final long updateAt;

    public final Album copy(long j, String name, long j2, long j3, boolean z, Long l, String str, Function2<? super Long, ? super Continuation<? super Asset>, ? extends Object> getCoverClosure) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(getCoverClosure, "getCoverClosure");
        return new Album(j, name, j2, j3, z, l, str, getCoverClosure);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Album)) {
            return false;
        }
        Album album = (Album) obj;
        return this.albumId == album.albumId && Intrinsics.areEqual(this.name, album.name) && this.createAt == album.createAt && this.updateAt == album.updateAt && this.isDeleted == album.isDeleted && Intrinsics.areEqual(this.coverLink, album.coverLink) && Intrinsics.areEqual(this.coverMd5, album.coverMd5) && Intrinsics.areEqual(this.getCoverClosure, album.getCoverClosure);
    }

    public final Asset getCover() {
        return (Asset) this.cover$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        long j = this.albumId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j2 = this.createAt;
        long j3 = this.updateAt;
        int i2 = (((((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        boolean z = this.isDeleted;
        int i3 = z;
        if (z != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        Long l = this.coverLink;
        int iHashCode2 = (i4 + (l != null ? l.hashCode() : 0)) * 31;
        String str2 = this.coverMd5;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Function2<? super Long, ? super Continuation<? super Asset>, ? extends Object> function2 = this.getCoverClosure;
        return iHashCode3 + (function2 != null ? function2.hashCode() : 0);
    }

    public final long getAlbumId() {
        return this.albumId;
    }

    public final Long getCoverLink() {
        return this.coverLink;
    }

    public final String getCoverMd5() {
        return this.coverMd5;
    }

    public final long getCreateAt() {
        return this.createAt;
    }

    public final Function2<Long, Continuation<? super Asset>, Object> getGetCoverClosure() {
        return this.getCoverClosure;
    }

    public final String getName() {
        return this.name;
    }

    public final long getUpdateAt() {
        return this.updateAt;
    }

    public final boolean isDeleted() {
        return this.isDeleted;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Album(albumId=");
        sb.append(this.albumId);
        sb.append(", name='");
        sb.append(this.name);
        sb.append("', updateAt=");
        sb.append(this.updateAt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCoverLink(Long l) {
        this.coverLink = l;
    }

    public final void setCoverMd5(String str) {
        this.coverMd5 = str;
    }

    public final void setGetCoverClosure(Function2<? super Long, ? super Continuation<? super Asset>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.getCoverClosure = function2;
    }

    public Album(long j, String name, long j2, long j3, boolean z, Long l, String str, Function2<? super Long, ? super Continuation<? super Asset>, ? extends Object> getCoverClosure) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(getCoverClosure, "getCoverClosure");
        this.albumId = j;
        this.name = name;
        this.createAt = j2;
        this.updateAt = j3;
        this.isDeleted = z;
        this.coverLink = l;
        this.coverMd5 = str;
        this.getCoverClosure = getCoverClosure;
        this.cover$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 3));
    }
}
