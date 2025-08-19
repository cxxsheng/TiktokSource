package com.bytedance.android.livesdk.drawsomething.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class DrawingPoint extends Message<DrawingPoint, Builder> {
    public static final ProtoAdapter<DrawingPoint> ADAPTER = new ProtoAdapter_DrawingPoint();
    public static final Integer DEFAULT_X = 0;
    public static final Integer DEFAULT_Y = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer x;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer y;

    public static final class ProtoAdapter_DrawingPoint extends ProtoAdapter<DrawingPoint> {
        public ProtoAdapter_DrawingPoint() {
            super(FieldEncoding.LENGTH_DELIMITED, DrawingPoint.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DrawingPoint redact(DrawingPoint drawingPoint) {
            Builder builderNewBuilder = drawingPoint.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DrawingPoint drawingPoint) {
            int iEncodedSizeWithTag;
            Integer num = drawingPoint.x;
            int iEncodedSizeWithTag2 = 0;
            if (num != null) {
                iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, num);
            } else {
                iEncodedSizeWithTag = 0;
            }
            Integer num2 = drawingPoint.y;
            if (num2 != null) {
                iEncodedSizeWithTag2 = ProtoAdapter.INT32.encodedSizeWithTag(2, num2);
            }
            return iEncodedSizeWithTag + iEncodedSizeWithTag2 + drawingPoint.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DrawingPoint decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.y(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.x(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DrawingPoint drawingPoint) {
            Integer num = drawingPoint.x;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, num);
            }
            Integer num2 = drawingPoint.y;
            if (num2 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num2);
            }
            protoWriter.writeBytes(drawingPoint.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DrawingPoint, Builder> {
        public Integer x;
        public Integer y;

        @Override // com.squareup.wire.Message.Builder
        public DrawingPoint build() {
            return new DrawingPoint(this.x, this.y, buildUnknownFields());
        }

        public Builder x(Integer num) {
            this.x = num;
            return this;
        }

        public Builder y(Integer num) {
            this.y = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.x = this.x;
        builder.y = this.y;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.x;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Integer num2 = this.y;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.x != null) {
            sb.append(", x=");
            sb.append(this.x);
        }
        if (this.y != null) {
            sb.append(", y=");
            sb.append(this.y);
        }
        sb.replace(0, 2, "DrawingPoint{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DrawingPoint)) {
            return false;
        }
        DrawingPoint drawingPoint = (DrawingPoint) obj;
        if (unknownFields().equals(drawingPoint.unknownFields()) && Internal.equals(this.x, drawingPoint.x) && Internal.equals(this.y, drawingPoint.y)) {
            return true;
        }
        return false;
    }

    public DrawingPoint(Integer num, Integer num2) {
        this(num, num2, ByteString.EMPTY);
    }

    public DrawingPoint(Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.x = num;
        this.y = num2;
    }
}
