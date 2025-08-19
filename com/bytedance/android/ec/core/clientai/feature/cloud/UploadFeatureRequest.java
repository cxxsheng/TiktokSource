package com.bytedance.android.ec.core.clientai.feature.cloud;

import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class UploadFeatureRequest implements Serializable {

    @SerializedName("features")
    public final List<ClientAIFeature> features;

    @SerializedName("user_id")
    public final String userID;

    private Object[] getObjects() {
        return new Object[]{this.userID, this.features};
    }

    public final UploadFeatureRequest copy(String userID, List<ClientAIFeature> features) {
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(features, "features");
        return new UploadFeatureRequest(userID, features);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadFeatureRequest) {
            return CheckNpe.checkEqual(((UploadFeatureRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadFeatureRequest:%s,%s", getObjects());
    }

    public final List<ClientAIFeature> getFeatures() {
        return this.features;
    }

    public final String getUserID() {
        return this.userID;
    }

    public UploadFeatureRequest() {
        this(ECUserService.INSTANCE.getCurrentUserId(), CollectionsKt__CollectionsKt.emptyList());
    }

    public UploadFeatureRequest(String userID, List<ClientAIFeature> features) {
        Intrinsics.checkNotNullParameter(userID, "userID");
        Intrinsics.checkNotNullParameter(features, "features");
        this.userID = userID;
        this.features = features;
    }
}
